import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnetion {
    private  static final String URL="jdbc:mysql://localhost:3306/CINEMA";
    private  static final String username="root";
    private  static final String password="ARABIA300";
    public static Connection getConnetion()throws SQLException {
        return DriverManager.getConnection(URL, username, password);
    }
}
