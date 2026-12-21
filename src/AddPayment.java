
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddPayment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD NEW PAYMENT =====");

        System.out.print("Enter Order ID: ");
        int orderId = sc.nextInt();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Payment Method: ");
        String method = sc.nextLine();

        String query = "INSERT INTO payments "
                + "(order_id, amount, payment_method, payment_status) "
                + "VALUES (?, ?, ?, 'Pending')";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, orderId);
            pst.setDouble(2, amount);
            pst.setString(3, method);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Added Successfully!");
            } else {
                System.out.println("Payment Not Added!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Adding Payment!");
            e.printStackTrace();
        }

        sc.close();
    }
}
