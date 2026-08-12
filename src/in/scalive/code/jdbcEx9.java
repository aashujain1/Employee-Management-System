
package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class jdbcEx9 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");
		Statement st=conn.createStatement();
		Scanner kb=new Scanner(System.in);
		
		System.out.println("How many records do you want to insert ?");
		int n=kb.nextInt();
		for(int i=1;i<=n;i++) {
		System.out.println("Enter empno:"); 
		int empno=kb.nextInt();
		System.out.println("Enter empname:"); 
		String empname=kb.next();
		System.out.println("Enter salary:"); 
		double sal=kb.nextDouble();
		System.out.println("Enter comm:"); 
		double comm=kb.nextDouble();
		System.out.println("Enter deptno:"); 
		int deptno=kb.nextInt();
		String sql = "insert into employee values(" + empno + ", '" + empname + "', " + sal + ", " + comm + ", " + deptno + ")";
		
		st.executeUpdate(sql);
		}
		
		System.out.println("Rec inserted:"+n);
		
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
	