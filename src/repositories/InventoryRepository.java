package repositories;

import java.util.HashMap;
import java.util.Map;

public class InventoryRepository {
    private Map<String, Integer> products = new HashMap<>();

    public void saveProduct(String productId, int quantity) {
        products.put(productId, quantity);
    }

    public Integer getQuantity(String productId) {
        return products.get(productId);
    }

    public boolean existsProduct(String productId) {
        return products.containsKey(productId);
    }

    public void removeProduct(String productId) {
        products.remove(productId);
    }

    public Map<String, Integer> getAllProducts() {
        return new HashMap<>(products);
    }

    public int getTotalCount() {
        return products.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
