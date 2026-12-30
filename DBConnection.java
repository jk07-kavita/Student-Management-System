import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Rohan@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("MySQL connected successfully!");

            return con;
        } catch (Exception e) {

System.out.println("connection failed");
            e.printStackTrace();
            return null;
        }
    }
}