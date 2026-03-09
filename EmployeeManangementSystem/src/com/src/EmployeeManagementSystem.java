package com.src;
import java.util.*;

	public class EmployeeManagementSystem {

	    static ArrayList<Employee> employees = new ArrayList<>();
	    static HashMap<Integer, Employee> employeeMap = new HashMap<>();
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        employees = EmployeeFileHandler.loadEmployees("employees.dat");

	        for (Employee e : employees) {
	            employeeMap.put(e.getId(), e);
	        }

	        while (true) {

	            System.out.println("\n===== Employee Management System =====");
	            System.out.println("1. Add Employee");
	            System.out.println("2. View Employees");
	            System.out.println("3. Update Employee");
	            System.out.println("4. Delete Employee");
	            System.out.println("5. Search by Name");
	            System.out.println("6. Search by Department");
	            System.out.println("7. Salary Report");
	            System.out.println("8. Save & Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    addEmployee();
	                    break;

	                case 2:
	                    viewEmployees();
	                    break;

	                case 3:
	                    updateEmployee();
	                    break;

	                case 4:
	                    deleteEmployee();
	                    break;

	                case 5:
	                    searchByName();
	                    break;

	                case 6:
	                    searchByDepartment();
	                    break;

	                case 7:
	                    EmployeeReportGenerator.generateSalaryReport(employees);
	                    break;

	                case 8:
	                    EmployeeFileHandler.saveEmployees(employees, "employees.dat");
	                    System.out.println("Exiting...");
	                    return;

	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	    }

	    static void addEmployee() {

	        try {
	            System.out.print("Enter ID: ");
	            int id = sc.nextInt();

	            if (employeeMap.containsKey(id)) {
	                System.out.println("Employee ID already exists!");
	                return;
	            }

	            sc.nextLine();

	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();

	            System.out.print("Enter Department: ");
	            String dept = sc.nextLine();

	            System.out.print("Enter Position: ");
	            String pos = sc.nextLine();

	            System.out.print("Enter Salary: ");
	            double salary = sc.nextDouble();
	            sc.nextLine();

	            System.out.print("Enter Join Date: ");
	            String date = sc.nextLine();

	            Employee emp = new Employee(id, name, dept, pos, salary, date);

	            employees.add(emp);
	            employeeMap.put(id, emp);

	            System.out.println("Employee added successfully.");

	        } catch (Exception e) {
	            System.out.println("Invalid input!");
	            sc.nextLine();
	        }
	    }

	    static void viewEmployees() {

	        if (employees.isEmpty()) {
	            System.out.println("No employees found.");
	            return;
	        }

	        for (Employee e : employees) {
	            System.out.println(e);
	        }
	    }

	    static void updateEmployee() {

	        System.out.print("Enter Employee ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        Employee emp = employeeMap.get(id);

	        if (emp == null) {
	            System.out.println("Employee not found.");
	            return;
	        }

	        System.out.print("Enter new Name: ");
	        emp.setName(sc.nextLine());

	        System.out.print("Enter new Department: ");
	        emp.setDepartment(sc.nextLine());

	        System.out.print("Enter new Position: ");
	        emp.setPosition(sc.nextLine());

	        System.out.print("Enter new Salary: ");
	        emp.setSalary(sc.nextDouble());

	        System.out.println("Employee updated.");
	    }

	    static void deleteEmployee() {

	        System.out.print("Enter Employee ID: ");
	        int id = sc.nextInt();

	        Employee emp = employeeMap.remove(id);

	        if (emp != null) {
	            employees.remove(emp);
	            System.out.println("Employee deleted.");
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    static void searchByName() {

	        sc.nextLine();
	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        for (Employee e : employees) {
	            if (e.getName().equalsIgnoreCase(name)) {
	                System.out.println(e);
	            }
	        }
	    }

	    static void searchByDepartment() {

	        sc.nextLine();
	        System.out.print("Enter Department: ");
	        String dept = sc.nextLine();

	        EmployeeReportGenerator.departmentReport(employees, dept);
	    }
	}

