package org.utils;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.MessageProperties;

public class RabbitMqPublisher {

    private static final String QUEUE = "qrcode_generation";
    private static final String HOST = "localhost";

    public static void publierIdPatient(int idPatient) {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // Queue durable : survit à un redémarrage de RabbitMQ
            channel.queueDeclare(QUEUE, true, false, false, null);

            String message = String.valueOf(idPatient);
            channel.basicPublish(
                    "",
                    QUEUE,
                    MessageProperties.PERSISTENT_TEXT_PLAIN,   // message persistant
                    message.getBytes("UTF-8")
            );
            System.out.println(" [x] QR code demandé pour le patient : " + message);

        } catch (Exception e) {
            // Ne pas faire échouer l'ajout du patient si RabbitMQ est indisponible
            System.err.println("⚠️ Impossible de publier dans RabbitMQ : " + e.getMessage());
            e.printStackTrace();
        }
    }
}