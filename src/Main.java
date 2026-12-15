import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final InventoryManager inventory = new InventoryManager();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("      SIMPLE INVENTORY TRACKER");
        System.out.println("==================================");

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    inventory.displayProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    sortProducts();
                    break;
                case 5:
                    removeProduct();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Inventory Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n------------ MAIN MENU ------------");
        System.out.println("1. Add Product");
        System.out.println("2. Display Products");
        System.out.println("3. Search Product");
        System.out.println("4. Sort Products");
        System.out.println("5. Remove Product");
        System.out.println("6. Exit");
        System.out.println("-----------------------------------");
    }

    private static void addProduct() {
        System.out.println("\n--- Add Product ---");

        int id;
        do {
            id = readInt("Enter product ID (positive number): ");
            if (id <= 0) {
                System.out.println("Product ID must be greater than zero.");
            }
        } while (id <= 0);

        String name;
        do {
            System.out.print("Enter product name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Product name cannot be empty.");
            }
        } while (name.isEmpty());

        double price = readNonNegativeDouble("Enter product price: ");
        int quantity = readNonNegativeInt("Enter available quantity: ");

        Product product = new Product(id, name, price, quantity);

        if (inventory.addProduct(product)) {
            System.out.println("Product added successfully.");
        } else {
            System.out.println("A product with this ID already exists.");
        }
    }

    private static void searchProduct() {
        System.out.println("\n--- Search Product ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");

        int choice = readInt("Choose search method: ");
        Product result = null;

        if (choice == 1) {
            int id = readInt("Enter product ID: ");
            result = inventory.searchById(id);
        } else if (choice == 2) {
            System.out.print("Enter product name: ");
            String name = scanner.nextLine().trim();
            result = inventory.searchByName(name);
        } else {
            System.out.println("Invalid search option.");
            return;
        }

        if (result != null) {
            System.out.println("Product found:");
            System.out.println(result);
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void sortProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty. Add products before sorting.");
            return;
        }

        System.out.println("\n--- Sort Products ---");
        System.out.println("1. Sort by Name (A to Z)");
        System.out.println("2. Sort by Price (Low to High)");
        System.out.println("3. Sort by Quantity (Low to High)");

        int choice = readInt("Choose sorting method: ");

        switch (choice) {
            case 1:
                inventory.sortByName();
                System.out.println("Products sorted by name.");
                break;
            case 2:
                inventory.sortByPrice();
                System.out.println("Products sorted by price.");
                break;
            case 3:
                inventory.sortByQuantity();
                System.out.println("Products sorted by quantity.");
                break;
            default:
                System.out.println("Invalid sorting option.");
                return;
        }

        inventory.displayProducts();
    }

    private static void removeProduct() {
        System.out.println("\n--- Remove Product ---");
        int id = readInt("Enter the product ID to remove: ");

        if (inventory.removeProduct(id)) {
            System.out.println("Product removed successfully.");
        } else {
            System.out.println("No product found with ID " + id + ".");
        }
    }

    // Reads an integer without crashing if the user enters text.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Value cannot be negative.");
        }
    }

    private static double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }
                System.out.println("Enter a valid non-negative price.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid price.");
            }
        }
    }
}
