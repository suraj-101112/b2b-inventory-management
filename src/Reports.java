
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Reports {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            Statement stmt = con.createStatement();

            // 1. TOTAL PRODUCTS REPORT
            String query1 = "SELECT COUNT(*) AS total_products FROM products";
            ResultSet rs1 = stmt.executeQuery(query1);

            if (rs1.next()) {
                System.out.println("\n===== TOTAL PRODUCTS REPORT =====");
                System.out.println("Total Products: " +
                        rs1.getInt("total_products"));
            }
            rs1.close();

            // 2. TOTAL SUPPLIERS REPORT
            String query2 = "SELECT COUNT(*) AS total_suppliers FROM suppliers";
            ResultSet rs2 = stmt.executeQuery(query2);

            if (rs2.next()) {
                System.out.println("\n===== TOTAL SUPPLIERS REPORT =====");
                System.out.println("Total Suppliers: " +
                        rs2.getInt("total_suppliers"));
            }
            rs2.close();

            // 3. TOTAL RETAILERS REPORT
            String query3 = "SELECT COUNT(*) AS total_retailers FROM retailers";
            ResultSet rs3 = stmt.executeQuery(query3);

            if (rs3.next()) {
                System.out.println("\n===== TOTAL RETAILERS REPORT =====");
                System.out.println("Total Retailers: " +
                        rs3.getInt("total_retailers"));
            }
            rs3.close();

            // 4. AVAILABLE STOCK REPORT
            String query4 =
                    "SELECT p.product_name, i.quantity " +
                    "FROM products p " +
                    "JOIN inventory i ON p.product_id = i.product_id";

            ResultSet rs4 = stmt.executeQuery(query4);

            System.out.println("\n===== AVAILABLE STOCK REPORT =====");

            while (rs4.next()) {
                System.out.println("Product: " +
                        rs4.getString("product_name"));
                System.out.println("Available Stock: " +
                        rs4.getInt("quantity"));
                System.out.println("-------------------------");
            }
            rs4.close();

            // 5. TOTAL ORDERS REPORT
            String query5 = "SELECT COUNT(*) AS total_orders FROM orders";
            ResultSet rs5 = stmt.executeQuery(query5);

            if (rs5.next()) {
                System.out.println("\n===== TOTAL ORDERS REPORT =====");
                System.out.println("Total Orders: " +
                        rs5.getInt("total_orders"));
            }
            rs5.close();

            // 6. PAYMENT REPORT
            String query6 =
                    "SELECT payment_id, order_id, amount, " +
                    "payment_method, payment_status FROM payments";

            ResultSet rs6 = stmt.executeQuery(query6);

            System.out.println("\n===== PAYMENT REPORT =====");

            while (rs6.next()) {
                System.out.println("Payment ID: " +
                        rs6.getInt("payment_id"));
                System.out.println("Order ID: " +
                        rs6.getInt("order_id"));
                System.out.println("Amount: " +
                        rs6.getDouble("amount"));
                System.out.println("Payment Method: " +
                        rs6.getString("payment_method"));
                System.out.println("Payment Status: " +
                        rs6.getString("payment_status"));
                System.out.println("-------------------------");
            }
            rs6.close();

            stmt.close();
            con.close();

            System.out.println("\nAll Reports Generated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
