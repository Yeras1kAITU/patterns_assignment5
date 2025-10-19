package product.decorator;

import product.Product;

public abstract class ProductDecorator implements Product {
    protected Product wrappedProduct;

    public ProductDecorator(Product product) {
        this.wrappedProduct = product;
    }

    @Override
    public double getPrice() {
        return wrappedProduct.getPrice();
    }

    @Override
    public String getDescription() {
        return wrappedProduct.getDescription();
    }
}
