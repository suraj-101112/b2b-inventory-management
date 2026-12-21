
import java.util.Scanner;

public class RetailerMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== RETAILER MANAGEMENT =====");
            System.out.println("1. View Retailers");
            System.out.println("2. Add Retailer");
            System.out.println("3. Update Retailer");
            System.out.println("4. Delete Retailer");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    RetailerView.main(new String[]{});
                    break;

                case 2:
                    AddRetailer.main(new String[]{});
                    break;

                case 3:
                    UpdateRetailer.main(new String[]{});
                    break;

                case 4:
                    DeleteRetailer.main(new String[]{});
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
