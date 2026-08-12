
package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class jdbcEx6 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");
		Statement st=conn.createStatement();
		Scanner kb=new Scanner(System.in);
		
		System.out.println("Enter deptno:"); 
		int deptno=kb.nextInt();
		
		System.out.println("Enter Increment amount for salary:");
		double increment=kb.nextDouble();
		
		String sql = "update employee set sal=sal+"+increment+"where deptno="+deptno;
		
		int count=st.executeUpdate(sql);
		if(count==0) {
			System.out.println("No recors updated");
		}else {
			System.out.println(count+" records updated");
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
	