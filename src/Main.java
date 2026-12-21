
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== B2B INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Product Management");
            System.out.println("2. Supplier Management");
            System.out.println("3. Retailer Management");
            System.out.println("4. Inventory Management");
            System.out.println("5. Order Management");
            System.out.println("6. Payment Management");
            System.out.println("7. Reports");
            System.out.println("8. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    ProductMenu.main(new String[]{});
                    break;

                case 2:
                    SupplierMenu.main(new String[]{});
                    break;

                case 3:
                    RetailerMenu.main(new String[]{});
                    break;

                case 4:
                    InventoryMenu.main(new String[]{});
                    break;

                case 5:
                    OrderMenu.main(new String[]{});
                    break;

                case 6:
                    PaymentMenu.main(new String[]{});
                    break;

                case 7:
                    Reports.main(new String[]{});
                    break;

                case 8:
                    System.out.println("Thank You for Using Our System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
