package presenters;

import entitites.Order;
import entitites.Product;
import repositories.ProductRepository;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderPresenter {

    private static final Logger logger = Logger.getLogger(OrderPresenter.class.getName());

    public void displayOrders(List<Order> orders, ProductRepository productRepo) {
        if (!logger.isLoggable(Level.INFO)) return;

        if (orders.isEmpty()) {
            logger.info("(No hay órdenes registradas)");
        } else {
            for (Order order : orders) {
                Product product = productRepo.findById(order.getProductId());
                String productName = (product != null) ? product.getName() : "Desconocido";

                logger.info(String.format("Orden ID: %s | Producto: %s (%s) | Cantidad: %d | Cliente: %s | Estado: %s",
                        order.getOrderId(),
                        productName,
                        order.getProductId(),
                        order.getQuantity(),
                        order.getCustomerEmail(),
                        order.getStatus()));
            }
        }
    }
}


