
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteSupplier {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE SUPPLIER =====");

        System.out.print("Enter Supplier ID to Delete: ");
        int supplierId = sc.nextInt();

        String query = "DELETE FROM suppliers WHERE supplier_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, supplierId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Supplier Deleted Successfully!");
            } else {
                System.out.println("Supplier ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Supplier!");
            e.printStackTrace();
        }

        sc.close();
    }
}
