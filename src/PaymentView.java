
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PaymentView {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM payments";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== PAYMENT LIST =====");

            while (rs.next()) {

                System.out.println("Payment ID: " + rs.getInt("payment_id"));

                System.out.println("Order ID: " + rs.getInt("order_id"));

                System.out.println("Payment Date: " + rs.getTimestamp("payment_date"));

                System.out.println("Amount: " + rs.getDouble("amount"));

                System.out.println("Payment Method: " + rs.getString("payment_method"));

                System.out.println("Payment Status: " + rs.getString("payment_status"));

                System.out.println("-------------------------");
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
