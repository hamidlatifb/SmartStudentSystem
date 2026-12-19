import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:ucanaccess://C:/Users/Hamid/Documents/NetBeansProjects/SmartStudentSystem/JavaDatabase/LoginDB.accdb";
        return DriverManager.getConnection(url);
    }
}
