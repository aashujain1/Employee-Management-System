package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcExample1 {
public static void main(String[] args) {

	try {
		Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
	System.out.println("Connection done");
	Statement st=conn.createStatement();
	ResultSet rs=st.executeQuery("Select e_name,sal,comm,e_id from employee");
	while(rs.next()) {
		String ename=rs.getString(1);
		double sal=rs.getDouble(2);
		double comm=rs.getDouble(3);
		int id=rs.getInt(4);
		System.out.println("Name:"+ename+",salary:"+sal+",commision:"+comm+",ID:"+id);
	}
	conn.close();
	System.out.println("Successfuly closed the connection");
	}
	catch(SQLException ex) {
		System.out.println("Exception"+ex.getMessage());
	}
	}
}
