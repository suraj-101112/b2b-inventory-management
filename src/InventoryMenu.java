
import java.util.Scanner;

public class InventoryMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Stock");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Inventory");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    InventoryView.main(new String[]{});
                    break;

                case 2:
                    AddStock.main(new String[]{});
                    break;

                case 3:
                    UpdateStock.main(new String[]{});
                    break;

                case 4:
                    DeleteInventory.main(new String[]{});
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
