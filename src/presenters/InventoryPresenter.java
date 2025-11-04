package presenters;

import entitites.Product;
import repositories.ProductRepository;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InventoryPresenter {

    private static final Logger logger = Logger.getLogger(InventoryPresenter.class.getName());

    public void displayInventory(Map<String, Integer> inventory, int total, ProductRepository productRepo) {
        if (!logger.isLoggable(Level.INFO)) return;

        logger.info(String.format("Total de productos en stock: %d", total));

        if (inventory.isEmpty()) {
            logger.info("(Sin productos en inventario)");
        } else {
            inventory.forEach((id, quantity) -> {
                Product product = productRepo.findById(id);
                String productName = (product != null) ? product.getName() : "Desconocido";
                logger.info(String.format("Producto ID: %-15s Nombre: %-20s Stock: %4d",
                        id, productName, quantity));
            });
        }
    }
}

