package com.src;
import java.util.ArrayList;

	public class EmployeeReportGenerator {

	    public static void generateSalaryReport(ArrayList<Employee> employees) {
	        double totalSalary = 0;

	        for (Employee emp : employees) {
	            totalSalary += emp.getSalary();
	        }

	        System.out.println("Total Salary Expense: " + totalSalary);
	    }

	    public static void departmentReport(ArrayList<Employee> employees, String department) {
	        System.out.println("Employees in Department: " + department);

	        for (Employee emp : employees) {
	            if (emp.getDepartment().equalsIgnoreCase(department)) {
	                System.out.println(emp);
	            }
	        }
	    }
	}

