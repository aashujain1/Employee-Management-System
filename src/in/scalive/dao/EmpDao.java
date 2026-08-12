package in.scalive.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import in.scalive.dbutil.DBConnection;
import in.scalive.pojo. EmpPojo;
public class EmpDao {
	
public static boolean addEmp(EmpPojo emp) throws SQLException {
   Connection conn=DBConnection.getDBConnection();
   PreparedStatement ps = conn.prepareStatement("Insert into EMPLOYEE values(?,?,?,?,?)");
   ps.setInt(1, emp.getEmpNo());
   ps.setString(2, emp.getEmpName());
   ps.setDouble(3, emp.getEmpSal());
   ps.setDouble(4, emp.getEmpComm());
   ps.setInt(5, emp.getDeptNo());
   int count=ps.executeUpdate();
   return count==1;
}
public static EmpPojo searchEmpById(int empId)throws SQLException{
	Connection conn=DBConnection.getDBConnection();
	PreparedStatement ps = conn.prepareStatement("Select * from EMPLOYEE where e_id=?");
	ps.setInt(1, empId);
	ResultSet rs=ps.executeQuery();
	if(rs.next()) {
		EmpPojo emp=new EmpPojo();
		emp.setEmpNo(empId);
		emp.setEmpName(rs.getString("e_name"));
		emp.setEmpSal(rs.getDouble("sal"));
		emp.setEmpComm(rs.getDouble("comm"));
		emp.setDeptNo(rs.getInt("deptno"));
		return emp;
	}
	return null;
}

public static List<EmpPojo> getAllEmp()throws SQLException{
	Connection conn=DBConnection.getDBConnection();
	Statement st = conn.createStatement();
	ResultSet rs=st.executeQuery("Select * from EMPLOYEE");
	List<EmpPojo>empList=new ArrayList<>();
	while(rs.next()) {
		EmpPojo emp=new EmpPojo();
		emp.setEmpNo(rs.getInt("e_id"));
		emp.setEmpName(rs.getString("e_name"));
		emp.setEmpSal(rs.getDouble("sal"));
		emp.setEmpComm(rs.getDouble("comm"));
		emp.setDeptNo(rs.getInt("deptno"));
		empList.add(emp);
	}
	return empList;
	
}

public static boolean updateEmp(int empId, EmpPojo emp)throws SQLException{
	Connection conn=DBConnection.getDBConnection();
	PreparedStatement ps = conn.prepareStatement("update employee set e_name=?, sal=?, comm=?, deptno=? where e_id=?");
	ps.setString(1, emp.getEmpName());
	ps.setDouble(2, emp.getEmpSal());
	ps.setDouble(3, emp.getEmpComm());
	ps.setInt(4, emp.getDeptNo());
	ps.setInt(5, empId);
	return ps.executeUpdate()==1;
}

public static boolean deleteEmp(int empId)throws SQLException{
	Connection conn=DBConnection.getDBConnection();
	PreparedStatement ps = conn.prepareStatement("delete from employee where e_id=?");
    ps.setInt(1, empId);
	return ps.executeUpdate()==1;
}

public static boolean deleteEmp(String empname)throws SQLException{
	Connection conn=DBConnection.getDBConnection();
	PreparedStatement ps = conn.prepareStatement("delete from employee where e_name=?");
    ps.setString(1, empname);
	return ps.executeUpdate()>=1;
}
}