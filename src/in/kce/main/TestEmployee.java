package in.kce.main;

import java.util.Scanner;
import in.kce.bean.Employee; 
import java.util.ArrayList;
import java.util.Iterator;


import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	while(true) {
	System.out.println("Employee Management"
			+ "1. Store Employee"
			+ "2. Update Employee"
			+ "3. Fetch one Employee"
			+ "4. Fetch All Employee"
			+ "5. Delete Employee");
	int option=new Scanner(System.in).nextInt();
	switch (option) {
	case 1: {
		System.out.println("Enter the empId:");
		int empId=s.nextInt();
		s.nextLine();
		System.out.println("Enter the empName:");
		String empName=s.nextLine();
		System.out.println("Enter the Designation:");
		String designation=s.nextLine();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.saveEmployee(empId, empName, designation);
		if(result) {
			System.out.println("Inserted successfully:");
		}break;
	}case 2: {
		System.out.println("Enter the empId:");
		int empId=s.nextInt();
		System.out.println("Enter the empName:");
		String empName=s.nextLine();
		System.out.println("Enter the Designation:");
		String designation=s.nextLine();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.updateEmployee(empId, empName, designation);
		if(result) {
			System.out.println("updated successfully:");
		}break;
	}case 3: {
		System.out.println("Enter the empId:");
		int empId=s.nextInt();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.deleteEmployee(empId);
		if(result) {
			System.out.println("updated successfully:");
		}
		break;
	}case 4: {
		System.out.println("Enter the empId:");
		int empId=s.nextInt();
		EmployeeService employeeService=new EmployeeService();
		Employee emp=employeeService.getEmployee(empId);
		if(emp!=null) {
			System.out.println("employeeid"+emp.getEmpId());
			System.out.println("employeename"+emp.getEmpName());
			System.out.println("employeeDesignation"+emp.getDesignation());
			
		}
		else {
			System.out.println("Failes to Fetch result");
		}
		break;
	}case 5 :{
		System.out.println("Enter the empId");
		EmployeeService employeeService=new EmployeeService();
		ArrayList al=employeeService.getAllEmployees();
		Iterator ref=al.iterator();
		while(ref.hasNext()) {
			System.out.println(ref.next());
		}
		break;
		}
	default:
		throw new IllegalArgumentException("Unexpected value: " + option);
	}
	}
}
}
