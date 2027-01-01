
import java.util.ArrayList;
import java.util.Scanner;

public class ReportGeneration {

    public void menu(Scanner sc, ArrayList<Product> products) {
        int choice;

        do {
            System.out.println("\n--- REPORT GENERATION ---");
            System.out.println("1. Complete Inventory Report");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Total Inventory Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    generateInventoryReport(products);
                    break;
                case 2:
                    generateLowStockReport(products);
                    break;
                case 3:
                    generateInventorySummary(products);
                    break;
                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    public void generateInventoryReport(ArrayList<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n========== INVENTORY REPORT ==========");
        for (Product product : products) {
            product.displayProduct();
        }
    }

    public void generateLowStockReport(ArrayList<Product> products) {
        int threshold = 5;
        boolean found = false;

        System.out.println("\n========== LOW STOCK REPORT ==========");

        for (Product product : products) {
            if (product.getQuantity() <= threshold) {
                product.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products found.");
        }
    }

    public void generateInventorySummary(ArrayList<Product> products) {
        int totalProducts = products.size();
        int totalQuantity = 0;
        double totalValue = 0;

        for (Product product : products) {
            totalQuantity += product.getQuantity();
            totalValue += product.getPrice() * product.getQuantity();
        }

        System.out.println("\n========== INVENTORY SUMMARY ==========");
        System.out.println("Total Products: " + totalProducts);
        System.out.println("Total Stock Quantity: " + totalQuantity);
        System.out.println("Total Inventory Value: " + totalValue);
    }
}
