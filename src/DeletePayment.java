
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeletePayment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE PAYMENT =====");

        System.out.print("Enter Payment ID to Delete: ");
        int paymentId = sc.nextInt();

        String query = "DELETE FROM payments WHERE payment_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, paymentId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Deleted Successfully!");
            } else {
                System.out.println("Payment ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Payment!");
            e.printStackTrace();
        }

        sc.close();
    }
}
