
import java.util.ArrayList;
import java.util.Scanner;

public class StockManagement {

    public void menu(Scanner sc, ArrayList<Product> products) {
        int choice;

        do {
            System.out.println("\n--- STOCK MANAGEMENT ---");
            System.out.println("1. View Stock");
            System.out.println("2. Purchase Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewStock(products);
                    break;
                case 2:
                    purchaseStock(sc, products);
                    break;
                case 3:
                    sellStock(sc, products);
                    break;
                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    public void viewStock(ArrayList<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {
            System.out.println(
                "ID: " + product.getProductId()
                + " | Name: " + product.getProductName()
                + " | Quantity: " + product.getQuantity()
            );
        }
    }

    public void purchaseStock(
            Scanner sc, ArrayList<Product> products) {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        for (Product product : products) {
            if (product.getProductId() == id) {
                System.out.print("Enter purchase quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {
                    System.out.println("Invalid quantity!");
                    return;
                }

                product.setQuantity(
                    product.getQuantity() + quantity
                );

                System.out.println("Stock purchased successfully!");
                return;
            }
        }

        System.out.println("Product ID not found!");
    }

    public void sellStock(
            Scanner sc, ArrayList<Product> products) {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        for (Product product : products) {
            if (product.getProductId() == id) {
                System.out.print("Enter sales quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {
                    System.out.println("Invalid quantity!");
                } else if (quantity > product.getQuantity()) {
                    System.out.println("Insufficient stock!");
                } else {
                    product.setQuantity(
                        product.getQuantity() - quantity
                    );

                    System.out.println("Sale recorded successfully!");
                }

                return;
            }
        }

        System.out.println("Product ID not found!");
    }
}
