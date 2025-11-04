package services;

import repositories.InventoryRepository;

import java.util.Map;

public class InventoryService {
    private InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

  //agrega productos al inventario
    public void addProduct(String productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        if (repository.existsProduct(productId)) {
            int currentQty = repository.getQuantity(productId);
            repository.saveProduct(productId, currentQty + quantity);
        } else {
            repository.saveProduct(productId, quantity);
        }
    }

   //elimina un producto del inventario
    public void removeProduct(String productId) {
        if (!repository.existsProduct(productId)) {
            throw new IllegalArgumentException("El producto no existe: " + productId);
        }
        repository.removeProduct(productId);
    }

  //verifica si hay suficiente stock
    public boolean hasStock(String productId, int quantity) {
        if (!repository.existsProduct(productId)) {
            return false;
        }
        return repository.getQuantity(productId) >= quantity;
    }

  //reduce el stock del inventario
    public void reduceStock(String productId, int quantity) {
        if (!hasStock(productId, quantity)) {
            throw new IllegalStateException("Stock insuficiente para: " + productId);
        }
        int currentQty = repository.getQuantity(productId);
        repository.saveProduct(productId, currentQty - quantity);
    }

    public Map<String, Integer> getAllInventory() {
        return repository.getAllProducts();
    }

    public int getTotalProducts() {
        return repository.getTotalCount();
    }
}

