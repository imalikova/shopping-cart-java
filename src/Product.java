public class Product {
    private final String name;
    private final double priceUsd;

    public Product(String name, double priceUsd) {
        this.name = name;
        this.priceUsd = priceUsd;
    }

    public String getName() {
        return name;
    }

    public double getPriceUsd() {
        return priceUsd;
    }
}