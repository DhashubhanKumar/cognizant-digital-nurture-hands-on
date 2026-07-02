package com.algorithms.friend.inventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Inventory manager using List-based storage.
 * Operations are O(N) due to linear scans, demonstrating an alternative design pattern.
 */
public class ListInventoryManager {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product != null) {
            products.add(product);
        }
    }

    public boolean updateProduct(String id, int stock, double price) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                product.setStockQuantity(stock);
                product.setUnitPrice(price);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProduct(String id) {
        Product toRemove = null;
        for (Product product : products) {
            if (product.getId().equals(id)) {
                toRemove = product;
                break;
            }
        }
        if (toRemove != null) {
            products.remove(toRemove);
            return true;
        }
        return false;
    }

    public Product getProduct(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        return null;
    }

    public int getCount() {
        return products.size();
    }
}
