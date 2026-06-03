package com.app.client;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.app.model.Employee;

import hibernateUtil.HibernateUtil;

/**
 * CURDEmpOpration class performs basic CRUD operations (Create, Read, Update, Delete)
 * for Employee records using Hibernate ORM.
 * 
 * It uses a menu-driven console-based interface.
 */
public class CURDEmpOpration {

    // --- Scanner for user input ---
    static Scanner sc = new Scanner(System.in);

    // --- Hibernate SessionFactory (shared across operations) ---
    private SessionFactory sf;

    public CURDEmpOpration() {
        this.sf = HibernateUtil.getSessionFactory();
    }

    /**
     * Inserts multiple Employee records into the database.
     */
    public void insertValue() {
        Session session = null;
        Transaction tx = null;

        try {
            session = sf.openSession();
            tx = session.beginTransaction();

            // --- Employee 1 ---
            Employee e1 = new Employee();
            e1.setEmpName("Manav");
            e1.setEmpMiddleName("Ramesh");
            e1.setEmpSurname("Pethe");
            e1.setEmpAddress("Pune");
            e1.setEmpDepartment("IT");
            e1.setEmpSalary(85000.75);

            // --- Employee 2 ---
            Employee e2 = new Employee();
            e2.setEmpName("Sneha");
            e2.setEmpMiddleName("Sunil");
            e2.setEmpSurname("Sharma");
            e2.setEmpAddress("Mumbai");
            e2.setEmpDepartment("HR");
            e2.setEmpSalary(78000.25);

            // --- Employee 3 ---
            Employee e3 = new Employee();
            e3.setEmpName("Rahul");
            e3.setEmpMiddleName("Suresh");
            e3.setEmpSurname("Patil");
            e3.setEmpAddress("Nagpur");
            e3.setEmpDepartment("Finance");
            e3.setEmpSalary(92000.50);

            // --- Employee 4 ---
            Employee e4 = new Employee();
            e4.setEmpName("Kavya");
            e4.setEmpMiddleName("Mohan");
            e4.setEmpSurname("Deshmukh");
            e4.setEmpAddress("Nashik");
            e4.setEmpDepartment("Marketing");
            e4.setEmpSalary(88000.00);

            // --- Employee 5 ---
            Employee e5 = new Employee();
            e5.setEmpName("Amit");
            e5.setEmpMiddleName("Prakash");
            e5.setEmpSurname("Kulkarni");
            e5.setEmpAddress("Aurangabad");
            e5.setEmpDepartment("Operations");
            e5.setEmpSalary(83000.90);

            List<Employee> list = new ArrayList<Employee>();
            list.add(e1);
            list.add(e2);
            list.add(e3);
            list.add(e4);
            list.add(e5);

            // Persist all employees to DB using Hibernate
            for (Employee e : list) {
                session.persist(e);
            }

            tx.commit();
            System.out.println("Data Inserted Successfully!");

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Failed to insert employee data: " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    /**
     * Deletes an Employee record from the database by ID.
     */
    public void deleteValue() {
        int del;
        try {
            System.out.println("Enter Employee ID to Delete Details:");
            del = sc.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("Invalid input. Please enter a numeric Employee ID.");
            sc.nextLine();
            return;
        }

        Session session = null;
        Transaction tx = null;

        try {
            session = sf.openSession();
            tx = session.beginTransaction();

            Employee emp = session.get(Employee.class, del);
            if (emp == null) {
                System.err.println("Employee with ID " + del + " not found. Nothing to delete.");
                tx.rollback();
                return;
            }

            session.delete(emp);
            tx.commit();
            System.out.println("Employee ID " + del + " Deleted Successfully!");

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Failed to delete employee ID " + del + ": " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    /**
     * Updates an existing Employee record in the database.
     */
    public void updateValue() {
        int id;
        String name, mName, surname, address, dep;
        double sal;

        try {
            System.out.println("Enter Employee ID to Update Employee Details:");
            id = sc.nextInt();

            System.out.println("Enter Employee Name to Update:");
            name = sc.next();

            System.out.println("Enter Employee Middle Name:");
            mName = sc.next();

            System.out.println("Enter Employee Surname:");
            surname = sc.next();

            System.out.println("Enter Employee Address:");
            address = sc.next();

            System.out.println("Enter Employee Department:");
            dep = sc.next();

            System.out.println("Enter Employee Salary:");
            sal = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.err.println("Invalid input. Please enter correct data types (numeric ID/salary, text for names).");
            sc.nextLine();
            return;
        }

        Session session = null;
        Transaction tx = null;

        try {
            session = sf.openSession();
            tx = session.beginTransaction();

            Employee emp = session.get(Employee.class, id);
            if (emp == null) {
                System.err.println("Employee with ID " + id + " not found. Cannot update.");
                tx.rollback();
                return;
            }

            emp.setEmpName(name);
            emp.setEmpMiddleName(mName);
            emp.setEmpSurname(surname);
            emp.setEmpAddress(address);
            emp.setEmpDepartment(dep);
            emp.setEmpSalary(sal);

            session.update(emp);
            tx.commit();
            System.out.println("Employee ID " + id + " Updated Successfully!");

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Failed to update employee ID " + id + ": " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    /**
     * Retrieves and displays Employee records by ID range (1 to 10).
     */
    public void retriveValue() {
        Session session = null;

        try {
            session = sf.openSession();

            for (int i = 1; i <= 10; i++) {
                Employee e = session.get(Employee.class, i);

                if (e != null) {
                    System.out.println("==============================");
                    System.out.println("Employee ID: " + e.getEmpId());
                    System.out.println("Employee Name: " + e.getEmpName());
                    System.out.println("Middle Name: " + e.getEmpMiddleName());
                    System.out.println("Surname: " + e.getEmpSurname());
                    System.out.println("Address: " + e.getEmpAddress());
                    System.out.println("Department: " + e.getEmpDepartment());
                    System.out.println("Salary: " + e.getEmpSalary());
                } else {
                    System.out.println("==============================");
                    System.out.println("Data not found for Employee ID: " + i);
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to retrieve employee data: " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    /**
     * Displays menu-driven console options for CRUD operations.
     * Uses a loop instead of recursion to avoid stack overflow on long sessions.
     */
    public void menu() {
        boolean running = true;

        while (running) {
            System.out.println("\n==============================");
            System.out.println("   Employee Management System ");
            System.out.println("==============================");
            System.out.println("Enter 1 for Insert The Data!");
            System.out.println("Enter 2 for Delete The Data!");
            System.out.println("Enter 3 for Update The Data!");
            System.out.println("Enter 4 for Retrieve The Data!");
            System.out.println("Enter 5 for Exit!");
            System.out.print("Enter Your Choice: ");

            int result;
            try {
                result = sc.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("Invalid choice! Please enter a number between 1 and 5.");
                sc.nextLine();
                continue;
            }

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
                    System.out.println("Exiting... Thank You!");
                    running = false;
                    break;

                default:
                    System.err.println("Invalid choice! Please enter 1-5.");
            }
        }
    }

    /**
     * Main method - program entry point.
     */
    public static void main(String[] args) {
        try {
            CURDEmpOpration empOpration = new CURDEmpOpration();
            empOpration.menu();
        } catch (ExceptionInInitializerError e) {
            System.err.println("Application failed to start: could not initialize Hibernate.");
            System.err.println("Cause: " + e.getCause().getMessage());
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
