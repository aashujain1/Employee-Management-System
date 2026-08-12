
package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class jdbcEx8 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");

		            // Prepare the SQL insert statement
		PreparedStatement ps = conn.prepareStatement("Update EMPLOYEE set sal=sal + ? where deptno=?");
		
		Scanner kb = new Scanner(System.in);
		System.out.println("Enter deptno:");
		int dno = kb.nextInt();
		
		System.out.println("Enter increment amount:");
		double incr = kb.nextDouble();
		
		ps.setDouble(1, incr);
		ps.setInt(2, dno);
		
		int count = ps.executeUpdate();
		if(count==0) {
		System.out.println("No emp found in deptno "+dno);
		}else {
		System.out.println(count+" employees got the increment");
		}

		        } catch (SQLException ex) {
		            System.out.println("Exception: " + ex.getMessage());
		        } finally {
		            try {
		                if (conn != null) {
		                    conn.close();
		                    System.out.println("Successfully closed the connection");
		                }
		            } catch (SQLException ex) {
		                System.out.println("Exception in closing the connection: " + ex.getMessage());
		            }
		        }
	}
}
