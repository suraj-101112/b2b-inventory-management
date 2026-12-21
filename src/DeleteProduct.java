
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE PRODUCT =====");

        System.out.print("Enter Product ID to Delete: ");
        int productId = sc.nextInt();

        String query = "DELETE FROM products WHERE product_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, productId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Product!");
            e.printStackTrace();
        }

        sc.close();
    }
}

