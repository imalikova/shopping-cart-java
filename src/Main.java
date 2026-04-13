public class Main {
    public static void main(String[] args) {
        ExchangeRateService exchangeRateService = new UsdToPlnExchangeRateService(4.0);

        ShoppingCart cart = new SimpleShoppingCart(exchangeRateService);

        Product laptop = new Product("Laptop", 1000.0);
        Product mouse = new Product("Mouse", 50.0);
        Product keyboard = new Product("Keyboard", 120.0);

        cart.addItem(laptop, 1);
        cart.addItem(mouse, 2);
        cart.addItem(keyboard, 1);

        cart.displayCart();
    }
}