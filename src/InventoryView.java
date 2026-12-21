
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class InventoryView {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM inventory";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== INVENTORY LIST =====");

            while (rs.next()) {

                System.out.println("Inventory ID: " + rs.getInt("inventory_id"));

                System.out.println("Product ID: " + rs.getInt("product_id"));

                System.out.println("Quantity: " + rs.getInt("quantity"));

                System.out.println("Last Updated: " + rs.getTimestamp("last_updated"));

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
