# Employee Management System

## Overview
The *Employee Management System* is a Java-based console application that helps manage employee records efficiently. It uses Java collections such as *ArrayList* and *HashMap* to store and manage employee data. The system supports *CRUD operations, employee search functionality, salary reporting, and **file persistence* to save and load data.

---

## Features
- Add new employees
- View all employee records
- Update employee details
- Delete employee records
- Search employees by *name* or *department*
- Generate *salary reports*
- Save and load employee data using *file handling*
- Exception handling for invalid inputs and file operations

---

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework (ArrayList, HashMap)
- File Handling (Serialization)
- Exception Handling

---

## Project Structure


EmployeeManagementSystem/
│
├── Employee.java
├── EmployeeManagementSystem.java
├── EmployeeFileHandler.java
└── EmployeeReportGenerator.java


### Employee.java
Defines the *Employee class* with attributes:
- id
- name
- department
- position
- salary
- joinDate

Includes constructors, getters, setters, and serialization.

### EmployeeManagementSystem.java
Main program that:
- Manages employee records
- Implements CRUD operations
- Provides menu-driven console interface

### EmployeeFileHandler.java
Handles *file operations*:
- Saving employee data
- Loading employee data from file

### EmployeeReportGenerator.java
Generates reports such as:
- Total salary expenditure
- Department-wise employee listing

---

## How to Run the Project

### 1. Compile the Java files
bash
javac *.java


### 2. Run the program
bash
java EmployeeManagementSystem


---

## Sample Menu


===== Employee Management System =====
1. Add Employee
2. View Employees
3. Update Employee
4. Delete Employee
5. Search by Name
6. Search by Department
7. Salary Report
8. Save & Exit


---

