
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE PRODUCT =====");

        System.out.print("Enter Product ID to Update: ");
        int productId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Category: ");
        String category = sc.nextLine();

        System.out.print("Enter New Description: ");
        String description = sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        String query = "UPDATE products SET product_name = ?, "
                + "category = ?, description = ?, price = ? "
                + "WHERE product_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, category);
            pst.setString(3, description);
            pst.setDouble(4, price);
            pst.setInt(5, productId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Updating Product!");
            e.printStackTrace();
        }

        sc.close();
    }
}
