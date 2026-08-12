package in.scalive.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import in.scalive.dao.EmpDao;
import in.scalive.dbutil.DBConnection;
import in.scalive.pojo.EmpPojo;

public class UseEmpMgmt {
	static Scanner kb=new Scanner(System.in);
    public static void main(String[] args) {
	int choice;
	do {
		System.out.println("Select an operation");
	
	System.out.println("1.Add\n2.Search\n3.View All\n4.Update\n5.Delete\n6.Quit");
	choice=kb.nextInt();
	switch(choice) {
	case 1->addEmp();
	case 2->searchEmp();
	case 3->viewAllEmp();
	case 4->updateEmp();
	case 5->deleteEmp();
	case 6->{
		System.out.println("Thank you for using the app.");
		DBConnection.closeDBConnection();
	}
	default->System.out.println("Wrong choice! Try again!");
	
	}
    }while(choice!=6);
	
    }
    
	private static void deleteEmp() {
		System.out.println("enter empId");
		int empId=kb.nextInt();
		try {
			boolean result= EmpDao.deleteEmp(empId);
			if(result) {
				System.out.println("Record deleted!");
			}else {
				System.out.println("Emp not found");
			}
		}catch(SQLException ex) {
			 System.out.println("DB error in deleting rec:" +ex.getMessage());;
		 }
	}
	
	
	private static void updateEmp() {
		System.out.println("enter Id of the empl to be updated:");
		int empId=kb.nextInt();		
		EmpPojo emp=new EmpPojo();
		emp.setEmpNo(empId);
		
		System.out.println("enter empname:");
		 emp.setEmpName(kb.next());
		 
		 System.out.println("enter salary:");
		 emp.setEmpSal(kb.nextDouble());
		 
		 System.out.println("enter comm:");
		 emp.setEmpComm(kb.nextDouble());
		 
		 System.out.println("enter deptno::");
		 emp.setDeptNo(kb.nextInt());
		 try {
			 boolean result=EmpDao.updateEmp(empId,emp);
			if(result)
				System.out.println("Emp updated");
			else
				System.out.println("Emp not found");
		 }catch(SQLException ex) {
			 System.out.println("DB error in updating rec:" +ex.getMessage());;
		 }
	}
	
	private static void viewAllEmp() {
		try {
			List<EmpPojo>empList=EmpDao.getAllEmp();
			if(empList.isEmpty()) {
				System.out.println("No records in th DB");
			}else {
				for(EmpPojo emp:empList) {
					System.out.println(emp);
				}
			}
		}catch(SQLException ex) {
			 System.out.println("DB error in fetching rec:" +ex.getMessage());;
		 }}
	
	private static void searchEmp() {
		System.out.println("enter empId");
		int empId=kb.nextInt();
		try {
			EmpPojo emp= EmpDao.searchEmpById(empId);
			if(emp!=null) {
				System.out.println("Record found!");
				System.out.println(emp);
			}else {
				System.out.println("Record not found!");
			}
		}catch(SQLException ex) {
			 System.out.println("DB error in searching rec:" +ex.getMessage());;
		 }
	}
	
	private static void addEmp() {
	 EmpPojo emp=new EmpPojo();
	 
	 System.out.println("enter empId:");
	 emp.setEmpNo(kb.nextInt());
	 
	 System.out.println("enter empname:");
	 emp.setEmpName(kb.next());
	 
	 System.out.println("enter salary:");
	 emp.setEmpSal(kb.nextDouble());
	 
	 System.out.println("enter comm:");
	 emp.setEmpComm(kb.nextDouble());
	 
	 System.out.println("enter deptno::");
	 emp.setDeptNo(kb.nextInt());
	 try {
		 boolean result=EmpDao.addEmp(emp);
		if(result)
			System.out.println("Emp added");
		else
			System.out.println("Emp not added");
	 }catch(SQLException ex) {
		 System.out.println("DB error in adding rec:" +ex.getMessage());;
	 }
	}
}
