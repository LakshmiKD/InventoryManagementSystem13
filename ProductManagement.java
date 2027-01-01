import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    private ArrayList<Product> products = new ArrayList<>();

    public void menu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n--- PRODUCT MANAGEMENT ---");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Exit");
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
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 3);
    }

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

        Product product = new Product(id, name, price, quantity);
        products.add(product);

        System.out.println("Product Added Successfully!");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No Products Available.");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
        }
    }
}