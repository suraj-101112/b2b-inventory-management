
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class SupplierView {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            String query = "SELECT * FROM suppliers";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("===== SUPPLIER LIST =====");

            while (rs.next()) {

                System.out.println("Supplier ID: "
                        + rs.getInt("supplier_id"));

                System.out.println("Supplier Name: "
                        + rs.getString("supplier_name"));

                System.out.println("Company Name: "
                        + rs.getString("company_name"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Address: "
                        + rs.getString("address"));

                System.out.println("--------------------------");
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
