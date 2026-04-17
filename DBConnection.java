import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Driver load
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/expense_manager",
                    "root",
                    "");

            System.out.println("Database Connected ✅");

        } catch (Exception e) {
            System.out.println("Connection Error ❌");
            e.printStackTrace();
        }
        return conn;
    }
}