public interface ShoppingCart {
    void addItem (Product product, int quantity);
    double getTotalUsd();
    double getTotalPln();
    void displayCart();
}


// User adds products to cart
// Cart calculates total in USD
// Exchange service converts total from USD to PLN
// Program prints both totals