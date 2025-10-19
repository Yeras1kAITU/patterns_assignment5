package facade;

import product.Product;
import service.InventoryService;
import service.PaymentService;
import service.ReceiptService;

public class ShopFacade {
    private PaymentService paymentService;
    private InventoryService inventoryService;
    private ReceiptService receiptService;

    public ShopFacade() {
        this.paymentService = new PaymentService();
        this.inventoryService = new InventoryService();
        this.receiptService = new ReceiptService();
    }

    public void purchase(Product product) {
        paymentService.processPayment(product.getPrice());
        inventoryService.updateInventory(product);
        receiptService.printReceipt(product);
    }
}
