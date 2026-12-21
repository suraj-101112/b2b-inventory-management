
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductView {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM products";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== PRODUCT LIST =====");

            while (rs.next()) {

                System.out.println("Product ID: " +
                        rs.getInt("product_id"));

                System.out.println("Product Name: " +
                        rs.getString("product_name"));

                System.out.println("Category: " +
                        rs.getString("category"));

                System.out.println("Price: " +
                        rs.getDouble("price"));

                           System.out.println("description: " +
                        rs.getString("description"));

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
