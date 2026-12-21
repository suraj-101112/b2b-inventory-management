
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteRetailer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE RETAILER =====");

        System.out.print("Enter Retailer ID to Delete: ");
        int retailerId = sc.nextInt();

        String query = "DELETE FROM retailers WHERE retailer_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, retailerId);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Retailer Deleted Successfully!");
            } else {
                System.out.println("Retailer ID Not Found!");
            }

            pst.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error Deleting Retailer!");
            e.printStackTrace();
        }

        sc.close();
    }
}
