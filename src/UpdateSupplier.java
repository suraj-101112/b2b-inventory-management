
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateSupplier {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE SUPPLIER =====");

        System.out.print("Enter Supplier ID to Update: ");
        int supplierId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Supplier Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Company Name: ");
        String company = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();

        String query = "UPDATE suppliers SET supplier_name = ?, "
                + "company_name = ?, phone = ?, email = ?, address = ? "
                + "WHERE supplier_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, company);
            pst.setString(3, phone);
            pst.setString(4, email);
            pst.setString(5, address);
            pst.setInt(6, supplierId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Supplier Updated Successfully!");
            } else {
                System.out.println("Supplier ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error Updating Supplier!");
            e.printStackTrace();

        }

        sc.close();
    }
}
