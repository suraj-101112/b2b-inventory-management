
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AdminLogin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String query =
                "SELECT * FROM admin WHERE username = ? AND password = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, " +
                        rs.getString("full_name"));

                rs.close();
                pst.close();
                con.close();

                Main.main(new String[]{});

            } else {

                System.out.println("\nInvalid Username or Password!");

                rs.close();
                pst.close();
                con.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
