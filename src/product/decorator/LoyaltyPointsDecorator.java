package product.decorator;

import product.Product;

public class LoyaltyPointsDecorator extends ProductDecorator {
    public LoyaltyPointsDecorator(Product product) {
        super(product);
    }

    public String getDescription() {
        return wrappedProduct.getDescription() + " + Loyalty Points Added";
    }
}
