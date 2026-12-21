
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteInventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE INVENTORY =====");

        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();

        String query = "DELETE FROM inventory WHERE product_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, productId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Inventory Record Deleted Successfully!");
            } else {
                System.out.println("Product ID Not Found in Inventory!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Inventory Record!");
            e.printStackTrace();
        }

        sc.close();
    }
}
