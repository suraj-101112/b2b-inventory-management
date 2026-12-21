
import java.util.Scanner;

public class SupplierMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SUPPLIER MANAGEMENT =====");
            System.out.println("1. View Suppliers");
            System.out.println("2. Add Supplier");
            System.out.println("3. Update Supplier");
            System.out.println("4. Delete Supplier");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    SupplierView.main(new String[]{});
                    break;

                case 2:
                    AddSupplier.main(new String[]{});
                    break;

                case 3:
                    UpdateSupplier.main(new String[]{});
                    break;

                case 4:
                    DeleteSupplier.main(new String[]{});
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }
}
