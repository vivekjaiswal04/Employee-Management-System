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

    private static final int MAX_STRING_LENGTH = 100;

    static Scanner sc = new Scanner(System.in);

    SessionFactory sf = HibernateUtil.getSessionFactory();

    /**
     * Reads an integer from the user with validation.
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    /**
     * Reads a positive double from the user with validation.
     */
    private double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = sc.nextDouble();
                sc.nextLine();
                if (value < 0) {
                    System.out.println("Value cannot be negative. Please try again.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Reads a non-empty, length-limited string from the user.
     */
    private String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            if (value.length() > MAX_STRING_LENGTH) {
                System.out.println("Input too long (max " + MAX_STRING_LENGTH + " characters). Please try again.");
                continue;
            }
            return value;
        }
    }

    /**
     * Inserts multiple Employee records into the database.
     */
    public void insertValue() {
        List<Employee> list = new ArrayList<>();

        Employee e1 = new Employee();
        e1.setEmpName("Manav");
        e1.setEmpMiddleName("Ramesh");
        e1.setEmpSurname("Pethe");
        e1.setEmpAddress("Pune");
        e1.setEmpDepartment("IT");
        e1.setEmpSalary(85000.75);

        Employee e2 = new Employee();
        e2.setEmpName("Sneha");
        e2.setEmpMiddleName("Sunil");
        e2.setEmpSurname("Sharma");
        e2.setEmpAddress("Mumbai");
        e2.setEmpDepartment("HR");
        e2.setEmpSalary(78000.25);

        Employee e3 = new Employee();
        e3.setEmpName("Rahul");
        e3.setEmpMiddleName("Suresh");
        e3.setEmpSurname("Patil");
        e3.setEmpAddress("Nagpur");
        e3.setEmpDepartment("Finance");
        e3.setEmpSalary(92000.50);

        Employee e4 = new Employee();
        e4.setEmpName("Kavya");
        e4.setEmpMiddleName("Mohan");
        e4.setEmpSurname("Deshmukh");
        e4.setEmpAddress("Nashik");
        e4.setEmpDepartment("Marketing");
        e4.setEmpSalary(88000.00);

        Employee e5 = new Employee();
        e5.setEmpName("Amit");
        e5.setEmpMiddleName("Prakash");
        e5.setEmpSurname("Kulkarni");
        e5.setEmpAddress("Aurangabad");
        e5.setEmpDepartment("Operations");
        e5.setEmpSalary(83000.90);

        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.add(e5);

        Session session = sf.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            for (Employee e : list) {
                session.persist(e);
            }
            tx.commit();
            System.out.println("Data Inserted Successfully!");
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            System.out.println("Error inserting data: " + ex.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Deletes an Employee record from the database by ID.
     */
    public void deleteValue() {
        int del = readInt("Enter Employee ID to Delete: ");

        Session session = sf.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Employee emp = session.get(Employee.class, del);
            if (emp != null) {
                session.remove(emp);
                tx.commit();
                System.out.println("Employee ID " + del + " Deleted Successfully!");
            } else {
                tx.rollback();
                System.out.println("Employee ID " + del + " not found.");
            }
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            System.out.println("Error deleting employee: " + ex.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Updates an existing Employee record in the database.
     */
    public void updateValue() {
        int id = readInt("Enter Employee ID to Update: ");

        Session session = sf.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Employee emp = session.get(Employee.class, id);
            if (emp == null) {
                tx.rollback();
                System.out.println("Employee ID " + id + " not found.");
                return;
            }

            emp.setEmpName(readString("Enter Employee Name: "));
            emp.setEmpMiddleName(readString("Enter Employee Middle Name: "));
            emp.setEmpSurname(readString("Enter Employee Surname: "));
            emp.setEmpAddress(readString("Enter Employee Address: "));
            emp.setEmpDepartment(readString("Enter Employee Department: "));
            emp.setEmpSalary(readPositiveDouble("Enter Employee Salary: "));

            session.merge(emp);
            tx.commit();
            System.out.println("Employee ID " + id + " Updated Successfully!");
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            System.out.println("Error updating employee: " + ex.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Retrieves and displays Employee records by ID range (1 to 10).
     */
    public void retriveValue() {
        Session session = sf.openSession();
        try {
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
        } finally {
            session.close();
        }
    }

    /**
     * Displays menu-driven console options for CRUD operations.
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

            int result = readInt("Enter Your Choice: ");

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
                    System.out.println("Invalid choice! Please enter 1-5.");
            }
        }
        sf.close();
    }

    /**
     * Main method - program entry point.
     */
    public static void main(String[] args) {
        CURDEmpOpration empOpration = new CURDEmpOpration();
        empOpration.menu();
    }
}
