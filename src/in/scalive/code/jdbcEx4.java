
package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcEx4 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");
		Statement st=conn.createStatement();
		String sql="insert into employee values(107,'Akshay',60000,10000,30)";
		
		int count=st.executeUpdate(sql);
		System.out.println("Record Inserted: "+count);
		
	}catch(SQLException ex) {
		System.out.println("Exception:"+ex.getMessage());
	}finally {
		try {
			if(conn!=null) {
				conn.close();
				System.out.println("Successfuly closed the connection");
			}
		}catch(SQLException ex) {
			System.out.println("Exception in closing the connection: "+ex.getMessage());
		}
	}
		}
	
	}
	