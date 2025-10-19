package service;

import product.Product;

public class ReceiptService {
    public void printReceipt(Product product) {
        System.out.println("Receipt: " + product.getDescription() + " | Total: $" + product.getPrice());
    }
}
