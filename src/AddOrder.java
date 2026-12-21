
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD NEW ORDER =====");

        System.out.print("Enter Retailer ID: ");
        int retailerId = sc.nextInt();

        System.out.print("Enter Total Amount: ");
        double totalAmount = sc.nextDouble();

        String query = "INSERT INTO orders "
                + "(retailer_id, total_amount, order_status) "
                + "VALUES (?, ?, 'Pending')";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, retailerId);
            pst.setDouble(2, totalAmount);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Order Added Successfully!");
            } else {
                System.out.println("Order Not Added!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Adding Order!");
            e.printStackTrace();
        }

        sc.close();
    }
}
