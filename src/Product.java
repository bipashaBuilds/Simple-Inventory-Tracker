public class Product {
    private final int productId;
    private final String productName;
    private final double price;
    private final int quantity;

    public Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | Name: %s | Price: %.2f | Quantity: %d",
            productId, productName, price, quantity
        );
    }
}
