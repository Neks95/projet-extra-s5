import os
import requests
import qrcode

API_URL = "http://localhost:8080/test_war_exploded/api/patients"
QR_URL = "http://192.168.4.89:8081/patient/{id}"
BASE_DIR = "/var/www/qrcdn"


def main():
    reponse = requests.get(API_URL, timeout=10)
    reponse.raise_for_status()
    patients = reponse.json()

    for p in patients:
        if p.get("hasQrcode"):
            continue

        id_patient = p["idPatient"]
        dossier = os.path.join(BASE_DIR, "patient", str(id_patient), "qrcode")
        os.makedirs(dossier, exist_ok=True)

        img = qrcode.make(QR_URL.format(id=id_patient)).get_image().convert("RGB")
        chemin = os.path.join(dossier, f"{id_patient}-qrcode.jpeg")
        img.save(chemin, "JPEG")

        maj = requests.post(
            API_URL + "/qrcode",
            data={
                "id": id_patient,
                "qrcodeUrl": f"patient/{id_patient}/qrcode/{id_patient}-qrcode.jpeg",
            },
            timeout=10,
        )
        maj.raise_for_status()

        print(f"QR code généré et enregistré : {chemin}")


if __name__ == "__main__":
    main()