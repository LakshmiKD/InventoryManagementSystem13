
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    private ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void menu(Scanner sc) {

        int choice;

        do {
            System.out.println("\n--- PRODUCT MANAGEMENT ---");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    updateProduct(sc);
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    // Add Product with validation
    public void addProduct(Scanner sc) {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (id <= 0) {
            System.out.println("Error: Product ID must be positive!");
            return;
        }

        if (name.trim().isEmpty()) {
            System.out.println("Error: Product name cannot be empty!");
            return;
        }

        if (price < 0) {
            System.out.println("Error: Price cannot be negative!");
            return;
        }

        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative!");
            return;
        }

        for (Product p : products) {
            if (p.getProductId() == id) {
                System.out.println("Error: Product ID already exists!");
                return;
            }
        }

        products.add(new Product(id, name, price, quantity));

        System.out.println("Product Added Successfully!");
    }

    // Display Products
    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No Products Available.");
            return;
        }

        System.out.println("\n--- PRODUCT LIST ---");

        for (Product product : products) {
            product.displayProduct();
        }
    }

    // Update Product with validation
    public void updateProduct(Scanner sc) {

        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Product product : products) {

            if (product.getProductId() == id) {

                System.out.print("Enter New Product Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter New Quantity: ");
                int quantity = sc.nextInt();

                if (name.trim().isEmpty()) {
                    System.out.println("Error: Product name cannot be empty!");
                    return;
                }

                if (price < 0) {
                    System.out.println("Error: Price cannot be negative!");
                    return;
                }

                if (quantity < 0) {
                    System.out.println("Error: Quantity cannot be negative!");
                    return;
                }

                product.setProductName(name);
                product.setPrice(price);
                product.setQuantity(quantity);

                System.out.println("Product Updated Successfully!");
                return;
            }
        }

        System.out.println("Error: Product ID Not Found!");
    }
}
