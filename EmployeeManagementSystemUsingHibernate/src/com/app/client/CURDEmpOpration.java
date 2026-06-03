package com.app.client;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.app.model.Employee;
import com.app.util.ConsoleHelper;
import com.app.util.SessionManager;

/**
 * CURDEmpOpration class performs basic CRUD operations (Create, Read, Update, Delete)
 * for Employee records using Hibernate ORM.
 * 
 * It uses a menu-driven console-based interface.
 */
public class CURDEmpOpration {

    // --- Scanner for user input ---
    static Scanner sc = new Scanner(System.in);

    /**
     * Inserts multiple Employee records into the database.
     */
    public void insertValue() {
        List<Employee> employees = Arrays.asList(
                new Employee("Manav",  "Ramesh",  "Pethe",     "Pune",       "IT",         85000.75),
                new Employee("Sneha",  "Sunil",   "Sharma",    "Mumbai",     "HR",         78000.25),
                new Employee("Rahul",  "Suresh",  "Patil",     "Nagpur",     "Finance",    92000.50),
                new Employee("Kavya",  "Mohan",   "Deshmukh",  "Nashik",     "Marketing",  88000.00),
                new Employee("Amit",   "Prakash", "Kulkarni",  "Aurangabad", "Operations", 83000.90)
        );

        SessionManager.executeInTransaction(session -> {
            for (Employee e : employees) {
                session.persist(e);
            }
        });

        System.out.println("✅ Data Inserted Successfully!");
    }

    /**
     * Deletes an Employee record from the database by ID.
     */
    public void deleteValue() {
        System.out.println("Enter Employee ID to Delete Details:");
        int del = sc.nextInt();

        SessionManager.executeInTransaction(session -> {
            Employee emp = session.get(Employee.class, del);
            if (emp != null) {
                session.delete(emp);
            }
        });

        System.out.println("✅ Employee ID " + del + " Deleted Successfully!");
    }

    /**
     * Updates an existing Employee record in the database.
     */
    public void updateValue() {
        System.out.println("Enter Employee ID to Update Employee Details:");
        int id = sc.nextInt();

        System.out.println("Enter Employee Name to Update:");
        String name = sc.next();

        System.out.println("Enter Employee Middle Name:");
        String mName = sc.next();

        System.out.println("Enter Employee Surname:");
        String surname = sc.next();

        System.out.println("Enter Employee Address:");
        String address = sc.next();

        System.out.println("Enter Employee Department:");
        String dep = sc.next();

        System.out.println("Enter Employee Salary:");
        double sal = sc.nextDouble();

        SessionManager.executeInTransaction(session -> {
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                emp.setEmpName(name);
                emp.setEmpMiddleName(mName);
                emp.setEmpSurname(surname);
                emp.setEmpAddress(address);
                emp.setEmpDepartment(dep);
                emp.setEmpSalary(sal);
                session.update(emp);
            }
        });

        System.out.println("✅ Employee ID " + id + " Updated Successfully!");
    }

    /**
     * Retrieves and displays Employee records by ID range (1 to 10).
     */
    public void retriveValue() {
        SessionManager.executeWithResult(session -> {
            for (int i = 1; i <= 10; i++) {
                Employee e = session.get(Employee.class, i);

                if (e != null) {
                    ConsoleHelper.printEmployeeDetails(e);
                } else {
                    ConsoleHelper.printSeparator();
                    System.out.println("Data not found for Employee ID: " + i);
                }
            }
            return null;
        });
    }

    /**
     * Displays menu-driven console options for CRUD operations.
     */
    public void menu() {
        System.out.println("\n" + ConsoleHelper.SEPARATOR);
        System.out.println("   Employee Management System ");
        System.out.println(ConsoleHelper.SEPARATOR);
        System.out.println("Enter 1 for Insert The Data!");
        System.out.println("Enter 2 for Delete The Data!");
        System.out.println("Enter 3 for Update The Data!");
        System.out.println("Enter 4 for Retrieve The Data!");
        System.out.println("Enter 5 for Exit!");
        System.out.print("Enter Your Choice: ");

        int result = sc.nextInt();

        switch (result) {
            case 1:
                insertValue();
                break;

            case 2:
                deleteValue();
                break;

            case 3:
                updateValue();
                break;

            case 4:
                retriveValue();
                break;

            case 5:
                System.out.println("🏁 Exiting... Thank You!");
                SessionManager.shutdown();
                System.exit(0);
                break;

            default:
                System.out.println("❌ Invalid choice! Please enter 1–5.");
        }

        // Recursive call to show menu again
        menu();
    }

    /**
     * Main method — program entry point.
     */
    public static void main(String[] args) {
        CURDEmpOpration empOpration = new CURDEmpOpration();
        empOpration.menu();
    }
}
