
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD NEW PRODUCT =====");

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Supplier ID: ");
        int supplierId = sc.nextInt();

        String query = "INSERT INTO products "
                + "(product_name, category, description, price, supplier_id) "
                + "VALUES (?, ?, ?, ?, ?)";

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
            pst.setInt(5, supplierId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Product Added Successfully!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Adding Product!");
            e.printStackTrace();
        }

       
    }
}
