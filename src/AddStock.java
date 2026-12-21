
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddStock {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD STOCK =====");

        System.out.print("Enter Product ID: ");
        int productId = sc.nextInt();

        System.out.print("Enter Quantity to Add: ");
        int quantity = sc.nextInt();

        String query = "UPDATE inventory SET quantity = quantity + ? "
                + "WHERE product_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, quantity);
            pst.setInt(2, productId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Stock Added Successfully!");
            } else {
                System.out.println("Product ID Not Found in Inventory!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
