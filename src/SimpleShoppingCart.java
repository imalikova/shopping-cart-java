import java.util.ArrayList;
import java.util.List;

public class SimpleShoppingCart implements ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    //interface reference
    private final ExchangeRateService exchangeRateService;

    // constructor. This runs when object is created.
    public SimpleShoppingCart(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }

    @Override
    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    @Override
    public double getTotalUsd() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPriceUsd();
        }
        return total;
    }

    @Override
    public double getTotalPln() {
        return exchangeRateService.convertUsdToPln(getTotalUsd());
    }

    @Override
    public void displayCart() {
        System.out.println("Cart:");
        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() + " x " + item.getQuantity());
        }
        System.out.println("Total USD: $" + getTotalUsd());
        System.out.println("Total PLN: " + getTotalPln());
    }
}