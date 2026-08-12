package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbcEx10 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");
		Scanner kb=new Scanner(System.in);
		System.out.println("Enter deptno:");
		int dn=kb.nextInt();
		Statement st=conn.createStatement();
		ResultSet rs=st.executeQuery("Select e_name,sal from employee where deptno="+dn);
		while(rs.next()) {
			String ename=rs.getString(1);
			double sal=rs.getDouble(2);
			System.out.println("Name:"+ename+",Salary:"+sal);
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
	