import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "root"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("An error occurred in the database connection: " + e.getMessage());
        }
        return conn;
    }
}