package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcEx3 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");
		Statement st=conn.createStatement();
		ResultSet rs=st.executeQuery("Select e_name,sal from employee");
		
		double total=0;
		int count=0;
		
		while(rs.next()) {
		String ename=rs.getString(1);
		double sal=rs.getDouble(2);
		
		total+=sal;
		System.out.println("Name:"+ename+",salary:"+sal);
		++count;
		
		System.out.println("Total salary:"+total);
		System.out.println("Average salary:"+total/count);
		}
		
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
	