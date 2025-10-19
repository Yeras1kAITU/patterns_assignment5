package service;

import product.Product;

public class InventoryService {
    public void updateInventory(Product product) {
        System.out.println("Inventory updated for: " + product.getDescription());
    }
}
