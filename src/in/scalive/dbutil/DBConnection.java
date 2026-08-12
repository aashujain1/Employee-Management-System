package in.scalive.dbutil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
private static Connection conn;
static{
try {
conn = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe", "employee","employee");
System.out.println("Connected with the DB");
}catch(SQLException ex) {
System.out.println("Could not open the conn:"+ex.getMessage());
System.exit(1);
}
}
public static Connection getDBConnection() {
return conn;
}
public static void closeDBConnection() {
try {
conn.close();
System.out.println("Disconnected with the DB");
}catch(SQLException ex) {
System.out.println("Could not close the conn:"+ex.getMessage());
}
}
}
