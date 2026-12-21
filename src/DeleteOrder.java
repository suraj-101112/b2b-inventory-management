
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE ORDER =====");

        System.out.print("Enter Order ID to Delete: ");
        int orderId = sc.nextInt();

        String query = "DELETE FROM orders WHERE order_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, orderId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Order Deleted Successfully!");
            } else {
                System.out.println("Order ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Order!");
            e.printStackTrace();
        }

        sc.close();
    }
}
