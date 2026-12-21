
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class RetailerView {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM retailers";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== RETAILER LIST =====");

            while (rs.next()) {

                System.out.println("Retailer ID: " + rs.getInt("retailer_id"));

                System.out.println("Retailer Name: " + rs.getString("retailer_name"));

                System.out.println("Shop Name: " + rs.getString("shop_name"));

                System.out.println("Phone: " + rs.getString("phone"));

                System.out.println("Email: " + rs.getString("email"));

                System.out.println("Address: " + rs.getString("address"));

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
