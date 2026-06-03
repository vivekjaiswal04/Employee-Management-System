package com.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empId;
    private String empName;
    private String empMiddleName;
    private String empSurname;
    private String empAddress;
    private String empDepartment;
    private double empSalary;

    // --- Constructors ---

    public Employee() {
    }

    public Employee(String empName, String empMiddleName, String empSurname,
                    String empAddress, String empDepartment, double empSalary) {
        this.empName = empName;
        this.empMiddleName = empMiddleName;
        this.empSurname = empSurname;
        this.empAddress = empAddress;
        this.empDepartment = empDepartment;
        this.empSalary = empSalary;
    }

    // --- Getters and Setters ---
    public int getEmpId() {
        return empId;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpMiddleName() {
        return empMiddleName;
    }
    public void setEmpMiddleName(String empMiddleName) {
        this.empMiddleName = empMiddleName;
    }

    public String getEmpSurname() {
        return empSurname;
    }
    public void setEmpSurname(String empSurname) {
        this.empSurname = empSurname;
    }

    public String getEmpAddress() {
        return empAddress;
    }
    public void setEmpAddress(String empAddress) {
        this.empAddress = empAddress;
    }

    public String getEmpDepartment() {
        return empDepartment;
    }
    public void setEmpDepartment(String empDepartment) {
        this.empDepartment = empDepartment;
    }

    public double getEmpSalary() {
        return empSalary;
    }
    public void setEmpSalary(double empSalary) {
        this.empSalary = empSalary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + empId
                + "\nEmployee Name: " + empName
                + "\nMiddle Name: " + empMiddleName
                + "\nSurname: " + empSurname
                + "\nAddress: " + empAddress
                + "\nDepartment: " + empDepartment
                + "\nSalary: \u20B9" + empSalary;
    }
}
