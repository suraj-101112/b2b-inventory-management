
import java.util.Scanner;

public class ProductMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== PRODUCT MANAGEMENT =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Main Menu");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    ProductView.main(new String[]{});
                    break;

                case 2:
                    AddProduct.main(new String[]{});
                    break;

                case 3:
                    UpdateProduct.main(new String[]{});
                    break;

                case 4:
                    DeleteProduct.main(new String[]{});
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
