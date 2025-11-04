package services;

import entitites.Order;
import repositories.OrderRepository;

import java.util.List;

public class OrderService {
    private OrderRepository orderRepository;
    private InventoryService inventoryService;
    private NotificationService notificationService;

    public OrderService(OrderRepository orderRepository,
                        InventoryService inventoryService,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.inventoryService = inventoryService;
        this.notificationService = notificationService;
    }

//crea y procesa una orden completa
    public void createOrder(String orderId, String productId, int quantity, String email) {
        // 1. Validar stock
        if (!inventoryService.hasStock(productId, quantity)) {
            throw new RuntimeException("No hay suficiente stock para: " + productId);
        }

        // 2. Crear orden
        Order order = new Order(orderId, productId, quantity, email);
        orderRepository.saveOrder(order);

        // 3. Reducir inventario (sincronización automática)
        inventoryService.reduceStock(productId, quantity);

        // 4. Confirmar orden
        order.confirm();

        // 5. Enviar notificación
        notificationService.sendOrderConfirmation(email, order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.getAllOrders();
    }
}

