package product.decorator;

import product.Product;

public class GiftWrapDecorator extends ProductDecorator {
    public GiftWrapDecorator(Product product) {
        super(product);
    }

    public double getPrice() {
        return wrappedProduct.getPrice() + 5.0;
    }

    public String getDescription() {
        return wrappedProduct.getDescription() + " + Gift Wrap($5.0)";
    }
}
