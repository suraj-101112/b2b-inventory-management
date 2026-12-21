
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderView {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM orders";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== ORDER LIST =====");

            while (rs.next()) {

                System.out.println("Order ID: " + rs.getInt("order_id"));

                System.out.println("Retailer ID: " + rs.getInt("retailer_id"));

                System.out.println("Order Date: " + rs.getTimestamp("order_date"));

                System.out.println("Total Amount: " + rs.getDouble("total_amount"));

                System.out.println("Order Status: " + rs.getString("order_status"));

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
