import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ---- Change these if your MySQL settings are different ----
    private static final String URL      = "jdbc:mysql://localhost:3306/attendance_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    // -----------------------------------------------------------

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found! Add mysql-connector-java.jar to classpath.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
