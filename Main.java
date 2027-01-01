
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductManagement pm = new ProductManagement();
        StockManagement sm = new StockManagement();
        ReportGeneration rg = new ReportGeneration();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("    INVENTORY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Product Management");
            System.out.println("2. Stock Management");
            System.out.println("3. Report Generation");
            System.out.println("4. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    pm.menu(sc);
                    break;

                case 2:
                    sm.menu(sc, pm.getProducts());
                    break;

                case 3:
                    rg.menu(sc, pm.getProducts());
                    break;

                case 4:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
