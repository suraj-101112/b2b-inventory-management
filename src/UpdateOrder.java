
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE ORDER STATUS =====");

        System.out.print("Enter Order ID: ");
        int orderId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Order Status: ");
        String status = sc.nextLine();

        String query = "UPDATE orders SET order_status = ? "
                + "WHERE order_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, status);
            pst.setInt(2, orderId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Order Status Updated Successfully!");
            } else {
                System.out.println("Order ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
