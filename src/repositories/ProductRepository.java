package repositories;

import entitites.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();

    public void saveProduct(Product product) {
        products.put(product.getId(), product);
    }

    public Product findById(String productId) {
        return products.get(productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }
}
