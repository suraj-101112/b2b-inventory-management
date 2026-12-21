
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdatePayment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE PAYMENT STATUS =====");

        System.out.print("Enter Payment ID: ");
        int paymentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Payment Status: ");
        String status = sc.nextLine();

        String query = "UPDATE payments SET payment_status = ? "
                + "WHERE payment_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, status);
            pst.setInt(2, paymentId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Status Updated Successfully!");
            } else {
                System.out.println("Payment ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
