
import java.util.Scanner;

public class OrderMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. View Orders");
            System.out.println("2. Add Order");
            System.out.println("3. Update Order");
            System.out.println("4. Delete Order");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    OrderView.main(new String[]{});
                    break;

                case 2:
                    AddOrder.main(new String[]{});
                    break;

                case 3:
                    UpdateOrder.main(new String[]{});
                    break;

                case 4:
                    DeleteOrder.main(new String[]{});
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
