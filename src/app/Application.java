package app;

import facade.ShopFacade;
import product.BasicProduct;
import product.Product;
import product.decorator.DiscountDecorator;
import product.decorator.GiftWrapDecorator;
import product.decorator.LoyaltyPointsDecorator;

class Application {
    public static void main(String[] args) {
        Product product = new BasicProduct("Sneakers", 100);

        product = new DiscountDecorator(product, 10);
        product = new GiftWrapDecorator(product);
        product = new LoyaltyPointsDecorator(product);

        ShopFacade shop = new ShopFacade();
        shop.purchase(product);
    }
}
