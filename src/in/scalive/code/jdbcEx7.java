
package in.scalive.code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class jdbcEx7 {
public static void main(String[] args) {
	Connection conn = null;
	try {
		conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","employee","employee");
		System.out.println("Connection done");

		            // Prepare the SQL insert statement
		            PreparedStatement ps = conn.prepareStatement("INSERT INTO EMPLOYEE VALUES (?, ?, ?, ?, ?)");
		            Scanner kb = new Scanner(System.in);

		            // Take input from user
		            System.out.print("Enter empno: ");
		            int empno = kb.nextInt();

		            System.out.print("Enter empname: ");
		            String empname = kb.next();

		            System.out.print("Enter salary: ");
		            double sal = kb.nextDouble();

		            System.out.print("Enter comm: ");
		            double comm = kb.nextDouble();

		            System.out.print("Enter deptno: ");
		            int deptno = kb.nextInt();

		            // Set values in prepared statement
		            ps.setInt(1, empno);
		            ps.setString(2, empname);
		            ps.setDouble(3, sal);
		            ps.setDouble(4, comm);
		            ps.setInt(5, deptno);

		            // Execute insert
		            int count = ps.executeUpdate();
		            System.out.println("Record inserted: " + count);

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
