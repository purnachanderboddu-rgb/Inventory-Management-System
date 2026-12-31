import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final InventoryManager inventory = new InventoryManager();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: inventory.displayProducts(); break;
                case 3: searchProduct(); break;
                case 4: updateProduct(); break;
                case 5: deleteProduct(); break;
                case 0: System.out.println("Thank you for using the system."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void addProduct() {
        System.out.print("Enter product ID: ");
        int id = readInt();
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = readInt();
        System.out.print("Enter price: ");
        double price = readDouble();

        if (quantity < 0 || price < 0) {
            System.out.println("Quantity and price cannot be negative.");
            return;
        }

        Product product = new Product(id, name, quantity, price);
        if (inventory.addProduct(product)) {
            System.out.println("Product added successfully.");
        } else {
            System.out.println("A product with this ID already exists.");
        }
    }

    private static void searchProduct() {
        System.out.print("Enter product ID to search: ");
        int id = readInt();
        Product product = inventory.searchProduct(id);
        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void updateProduct() {
        System.out.print("Enter product ID to update: ");
        int id = readInt();
        System.out.print("Enter new product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new quantity: ");
        int quantity = readInt();
        System.out.print("Enter new price: ");
        double price = readDouble();

        if (quantity < 0 || price < 0) {
            System.out.println("Quantity and price cannot be negative.");
            return;
        }

        if (inventory.updateProduct(id, name, quantity, price)) {
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void deleteProduct() {
        System.out.print("Enter product ID to delete: ");
        int id = readInt();
        if (inventory.deleteProduct(id)) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid price: ");
            }
        }
    }
}
