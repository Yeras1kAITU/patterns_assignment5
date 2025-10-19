package product.decorator;

import product.Product;

public class DiscountDecorator extends ProductDecorator {
    private double discountPercent;

    public DiscountDecorator(Product product, double discountPercent) {
        super(product);
        this.discountPercent = discountPercent;
    }

    public DiscountDecorator(Product product, int discountPercent) {
        super(product);
        this.discountPercent = discountPercent;
    }

    @Override
    public double getPrice() {
        return wrappedProduct.getPrice() * (1 - discountPercent / 100);
    }

    @Override
    public String getDescription() {
        return wrappedProduct.getDescription() + " (Discount " + discountPercent + "%)";
    }
}
