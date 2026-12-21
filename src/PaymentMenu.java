
import java.util.Scanner;

public class PaymentMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== PAYMENT MANAGEMENT =====");
            System.out.println("1. View Payments");
            System.out.println("2. Add Payment");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    PaymentView.main(new String[]{});
                    break;

                case 2:
                    AddPayment.main(new String[]{});
                    break;

                case 3:
                    UpdatePayment.main(new String[]{});
                    break;

                case 4:
                    DeletePayment.main(new String[]{});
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
