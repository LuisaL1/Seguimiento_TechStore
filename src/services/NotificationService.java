package services;

import entitites.Order;

import java.util.logging.Logger;

public class NotificationService {

    //envia confirmacion por orden de email
    public void sendOrderConfirmation(String email, Order order) {
        String message = buildOrderMessage(order);
        sendEmail(email, "Confirmación de Orden", message);
    }

    private String buildOrderMessage(Order order) {
        return String.format(
                "Orden confirmada exitosamente\n" +
                        "ID de Orden: %s\n" +
                        "Producto: %s\n" +
                        "Cantidad: %d\n" +
                        "Estado: %s",
                order.getOrderId(),
                order.getProductId(),
                order.getQuantity(),
                order.getStatus()
        );
    }

    private static final Logger logger = Logger.getLogger(NotificationService.class.getName());

    private void sendEmail(String to, String subject, String body) {
        // Verifica si el nivel INFO está habilitado antes de construir el mensaje
        if (logger.isLoggable(java.util.logging.Level.INFO)) {
            String message = String.format(
                    "\n📧 ===== EMAIL ENVIADO =====\n" +
                            "Para: %s\n" +
                            "Asunto: %s\n" +
                            "Mensaje:\n%s\n" +
                            "============================\n",
                    to, subject, body
            );
            logger.info(message);
        }
    }
}
