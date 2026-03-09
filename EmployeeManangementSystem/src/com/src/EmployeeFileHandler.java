package com.src;
import java.io.*;
import java.util.ArrayList;

	public class EmployeeFileHandler {

	    public static void saveEmployees(ArrayList<Employee> employees, String fileName) {
	        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
	            oos.writeObject(employees);
	            System.out.println("Employees saved successfully.");
	        } catch (IOException e) {
	            System.out.println("Error saving employees: " + e.getMessage());
	        }
	    }

	    public static ArrayList<Employee> loadEmployees(String fileName) {
	        ArrayList<Employee> employees = new ArrayList<>();

	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
	            employees = (ArrayList<Employee>) ois.readObject();
	        } catch (FileNotFoundException e) {
	            System.out.println("File not found. Starting with empty employee list.");
	        } catch (Exception e) {
	            System.out.println("Error loading employees: " + e.getMessage());
	        }

	        return employees;
	    }
	}

