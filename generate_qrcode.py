import os
import requests
import qrcode
import pika

RABBITMQ_HOST = "localhost"
QUEUE = "qrcode_generation"

API_URL = "http://localhost:8080/test_war_exploded/api/patients"
FICHE_URL = API_URL + "/fiche"
QRCODE_URL = API_URL + "/qrcode"
QR_URL = "http://localhost:8081/patient/{id}"
BASE_DIR = "/var/www/qrcdn"


def generer_qrcode_patient(id_patient):
    """Génère le QR code d'un patient. Retourne l'id ou None si introuvable."""
    # 1. Récupérer le patient
    reponse = requests.get(FICHE_URL, params={"id": id_patient}, timeout=10)
    reponse.raise_for_status()
    patient = reponse.json()

    if patient is None:
        print(f"⚠️ Patient {id_patient} introuvable, message ignoré.")
        return None

    # 2. Idempotence : si déjà fait, on ne régénère pas
    if patient.get("hasQrcode"):
        print(f"ℹ️ Patient {id_patient} possède déjà un QR code.")
        return id_patient

    # 3. Dossier de destination
    dossier = os.path.join(BASE_DIR, "patient", str(id_patient), "qrcode")
    os.makedirs(dossier, exist_ok=True)

    # 4. Génération de l'image
    img = qrcode.make(QR_URL.format(id=id_patient)).get_image().convert("RGB")
    chemin = os.path.join(dossier, f"{id_patient}-qrcode.jpeg")
    img.save(chemin, "JPEG")

    # 5. Notification de l'API
    maj = requests.post(
        QRCODE_URL,
        data={
            "id": id_patient,
            "qrcodeUrl": f"patient/{id_patient}/qrcode/{id_patient}-qrcode.jpeg",
        },
        timeout=10,
    )
    maj.raise_for_status()

    print(f"✅ QR code généré pour le patient {id_patient} : {chemin}")
    return id_patient


def callback(ch, method, properties, body):
    try:
        id_patient = int(body.decode("utf-8"))
        generer_qrcode_patient(id_patient)
        ch.basic_ack(delivery_tag=method.delivery_tag)       # succès → on ack
    except Exception as e:
        print(f"❌ Erreur pour {body!r} : {e}")
        # requeue=False : on n'inonde pas la queue en cas d'erreur permanente
        # (mettre requeue=True si vous voulez des retries automatiques)
        ch.basic_nack(delivery_tag=method.delivery_tag, requeue=False)


def main():
    connection = pika.BlockingConnection(
        pika.ConnectionParameters(host=RABBITMQ_HOST)
    )
    channel = connection.channel()

    # Queue durable (cohérent avec côté Java)
    channel.queue_declare(queue=QUEUE, durable=True)

    # Un seul message traité à la fois
    channel.basic_qos(prefetch_count=1)

    channel.basic_consume(queue=QUEUE, on_message_callback=callback)

    print(f" [*] En attente de messages sur '{QUEUE}'. Ctrl+C pour quitter.")
    try:
        channel.start_consuming()
    except KeyboardInterrupt:
        print("\nArrêt du worker.")
        channel.stop_consuming()
    connection.close()


if __name__ == "__main__":
    main()