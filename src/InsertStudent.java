import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertStudent {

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

            String sql =
                    "INSERT INTO Students(student_name,email,department) " +
                    "VALUES('Vaibhav Sharma','vaibhav@gmail.com','CSE')";

            int rows = stmt.executeUpdate(sql);

            System.out.println(rows + " record inserted successfully!");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}