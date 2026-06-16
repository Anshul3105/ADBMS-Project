import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteEnrollment {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/UniversityDB";
        String username = "root";
        String password = "0831";

        try {

            Connection con = DriverManager.getConnection(
                    url,
                    username,
                    password);

            Statement stmt = con.createStatement();

            String query =
                    "DELETE FROM Enrollments " +
                    "WHERE enrollment_status='DROPPED'";

            int rows = stmt.executeUpdate(query);

            System.out.println(rows + " enrollment deleted!");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}