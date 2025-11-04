package principal;

import entitites.Product;
import presenters.InventoryPresenter;
import presenters.OrderPresenter;
import repositories.InventoryRepository;
import repositories.OrderRepository;
import repositories.ProductRepository;
import services.InventoryService;
import services.NotificationService;
import services.OrderService;

import java.util.logging.Level;
import java.util.logging.Logger;

public class TechStoreApp {

    private static final Logger logger = Logger.getLogger(TechStoreApp.class.getName());

    public static void main(String[] args) {
        TechStoreApp app = new TechStoreApp();
        app.run();
    }

    public void run() {
        if (!logger.isLoggable(Level.INFO)) return;

        logger.info("SISTEMA DE GESTIÓN DE INVENTARIO - TechStore (Versión Refactorizada)");

        // ===== INICIALIZACIÓN DE CAPAS =====
        InventoryRepository inventoryRepo = new InventoryRepository();
        OrderRepository orderRepo = new OrderRepository();
        ProductRepository productRepo = new ProductRepository();

        InventoryService inventoryService = new InventoryService(inventoryRepo);
        NotificationService notificationService = new NotificationService();
        OrderService orderService = new OrderService(orderRepo, inventoryService, notificationService);

        InventoryPresenter inventoryPresenter = new InventoryPresenter();
        OrderPresenter orderPresenter = new OrderPresenter();

        // ===== CONFIGURACIÓN INICIAL =====
        logger.info("PASO 1: Configurando catálogo de productos...");

        Product laptop = new Product("LAPTOP001", "Dell XPS 15", 1500.00);
        Product mouse = new Product("MOUSE001", "Logitech MX Master", 99.99);
        Product keyboard = new Product("KEY001", "Mechanical RGB Keyboard", 150.00);
        Product monitor = new Product("MONITOR001", "LG UltraWide 34\"", 450.00);

        productRepo.saveProduct(laptop);
        productRepo.saveProduct(mouse);
        productRepo.saveProduct(keyboard);
        productRepo.saveProduct(monitor);

        logger.info("Productos registrados en el catálogo");

        // ===== AGREGAR INVENTARIO INICIAL =====
        logger.info("PASO 2: Agregando inventario inicial...");
        inventoryService.addProduct("LAPTOP001", 10);
        inventoryService.addProduct("MOUSE001", 50);
        inventoryService.addProduct("KEY001", 30);
        inventoryService.addProduct("MONITOR001", 15);
        logger.info("Inventario inicial agregado");

        // ===== MOSTRAR INVENTARIO INICIAL =====
        logger.info("PASO 3: Mostrando inventario inicial...");
        inventoryPresenter.displayInventory(
                inventoryService.getAllInventory(),
                inventoryService.getTotalProducts(),
                productRepo
        );

        // ===== PROCESAR ÓRDENES =====
        logger.info("PASO 4: Procesando órdenes de clientes...");
        try {
            logger.info("Creando Orden #1...");
            orderService.createOrder("ORD001", "LAPTOP001", 2, "juan.perez@email.com");
            logger.info("Orden #1 procesada exitosamente");

            logger.info("Creando Orden #2...");
            orderService.createOrder("ORD002", "MOUSE001", 5, "maria.garcia@email.com");
            logger.info("Orden #2 procesada exitosamente");

            logger.info("Creando Orden #3...");
            orderService.createOrder("ORD003", "KEY001", 3, "carlos.lopez@email.com");
            logger.info("Orden #3 procesada exitosamente");

        } catch (Exception e) {
            logger.severe(String.format("Error al procesar orden: %s", e.getMessage()));
        }

        // ===== MOSTRAR INVENTARIO ACTUALIZADO =====
        logger.info("PASO 5: Mostrando inventario actualizado...");
        inventoryPresenter.displayInventory(
                inventoryService.getAllInventory(),
                inventoryService.getTotalProducts(),
                productRepo
        );

        // ===== MOSTRAR ÓRDENES =====
        logger.info("PASO 6: Mostrando todas las órdenes...");
        orderPresenter.displayOrders(orderService.getAllOrders(), productRepo);

        // ===== PRUEBA DE ERROR: Stock insuficiente =====
        logger.info("PASO 7: Intentando orden con stock insuficiente...");
        try {
            logger.info("Creando orden de 100 laptops (solo hay 8 disponibles)...");
            orderService.createOrder("ORD004", "LAPTOP001", 100, "test@email.com");
        } catch (Exception e) {
            logger.warning(String.format("Error esperado: %s", e.getMessage()));
            logger.info("El sistema validó correctamente el stock");
        }

        // ===== AGREGAR MÁS INVENTARIO =====
        logger.info("PASO 8: Reabasteciendo inventario...");
        inventoryService.addProduct("LAPTOP001", 20);
        inventoryService.addProduct("MOUSE001", 30);
        logger.info("Inventario reabastecido");

        // ===== MOSTRAR INVENTARIO FINAL =====
        logger.info("PASO 9: Inventario final...");
        inventoryPresenter.displayInventory(
                inventoryService.getAllInventory(),
                inventoryService.getTotalProducts(),
                productRepo
        );
    }
}
