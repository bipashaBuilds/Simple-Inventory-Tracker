import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class InventoryManager {
    private final ArrayList<Product> products;

    public InventoryManager() {
        products = new ArrayList<>();
    }

    public boolean addProduct(Product product) {
        if (searchById(product.getProductId()) != null) {
            return false; // Product IDs must be unique.
        }

        products.add(product);
        return true;
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("The inventory is empty.");
            return;
        }

        System.out.println("\n---------------- INVENTORY ----------------");
        System.out.printf("%-8s %-20s %-12s %-10s%n",
                "ID", "NAME", "PRICE", "QUANTITY");
        System.out.println("------------------------------------------------------");

        for (Product product : products) {
            System.out.printf("%-8d %-20s ₹%-11.2f %-10d%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getPrice(),
                    product.getQuantity());
        }
        System.out.println("------------------------------------------------------");
    }

    // Linear search by product ID.
    public Product searchById(int productId) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }

    // Linear search by product name (case-insensitive).
    public Product searchByName(String productName) {
        for (Product product : products) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }

    public boolean removeProduct(int productId) {
        Product product = searchById(productId);

        if (product == null) {
            return false;
        }

        products.remove(product);
        return true;
    }

    public void sortByName() {
        Collections.sort(products,
                Comparator.comparing(Product::getProductName,
                        String.CASE_INSENSITIVE_ORDER));
    }

    public void sortByPrice() {
        Collections.sort(products,
                Comparator.comparingDouble(Product::getPrice));
    }

    public void sortByQuantity() {
        Collections.sort(products,
                Comparator.comparingInt(Product::getQuantity));
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }
}
