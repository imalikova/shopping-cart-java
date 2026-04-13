public class Product {
    private String name;
    private double priceUsd;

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