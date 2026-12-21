
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddRetailer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD NEW RETAILER =====");

        System.out.print("Enter Retailer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Shop Name: ");
        String shop = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        String query = "INSERT INTO retailers "
                + "(retailer_name, shop_name, phone, email, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, shop);
            pst.setString(3, phone);
            pst.setString(4, email);
            pst.setString(5, address);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Retailer Added Successfully!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
