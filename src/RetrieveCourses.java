import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RetrieveCourses {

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
                    "SELECT s.student_name, c.course_name, e.enrollment_status " +
                    "FROM Students s " +
                    "JOIN Enrollments e ON s.student_id = e.student_id " +
                    "JOIN Courses c ON c.course_id = e.course_id " +
                    "WHERE s.student_id = 1";

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("Courses Enrolled:");

            while(rs.next()) {

                System.out.println(
                        rs.getString("student_name")
                        + " -> "
                        + rs.getString("course_name")
                        + " ("
                        + rs.getString("enrollment_status")
                        + ")"
                );
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}