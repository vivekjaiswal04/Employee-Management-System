package com.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Employee entity model class.
 * Validates getters/setters, default values, and JPA annotations.
 */
class EmployeeTest {

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee();
    }

    @Test
    @DisplayName("Default constructor creates Employee with default values")
    void testDefaultConstructor() {
        assertNotNull(employee);
        assertEquals(0, employee.getEmpId());
        assertNull(employee.getEmpName());
        assertNull(employee.getEmpMiddleName());
        assertNull(employee.getEmpSurname());
        assertNull(employee.getEmpAddress());
        assertNull(employee.getEmpDepartment());
        assertEquals(0.0, employee.getEmpSalary());
    }

    @Test
    @DisplayName("setEmpId and getEmpId work correctly")
    void testEmpId() {
        employee.setEmpId(101);
        assertEquals(101, employee.getEmpId());
    }

    @Test
    @DisplayName("setEmpName and getEmpName work correctly")
    void testEmpName() {
        employee.setEmpName("John");
        assertEquals("John", employee.getEmpName());
    }

    @Test
    @DisplayName("setEmpMiddleName and getEmpMiddleName work correctly")
    void testEmpMiddleName() {
        employee.setEmpMiddleName("Michael");
        assertEquals("Michael", employee.getEmpMiddleName());
    }

    @Test
    @DisplayName("setEmpSurname and getEmpSurname work correctly")
    void testEmpSurname() {
        employee.setEmpSurname("Doe");
        assertEquals("Doe", employee.getEmpSurname());
    }

    @Test
    @DisplayName("setEmpAddress and getEmpAddress work correctly")
    void testEmpAddress() {
        employee.setEmpAddress("123 Main St, Springfield");
        assertEquals("123 Main St, Springfield", employee.getEmpAddress());
    }

    @Test
    @DisplayName("setEmpDepartment and getEmpDepartment work correctly")
    void testEmpDepartment() {
        employee.setEmpDepartment("Engineering");
        assertEquals("Engineering", employee.getEmpDepartment());
    }

    @Test
    @DisplayName("setEmpSalary and getEmpSalary work correctly")
    void testEmpSalary() {
        employee.setEmpSalary(75000.50);
        assertEquals(75000.50, employee.getEmpSalary(), 0.001);
    }

    @Test
    @DisplayName("Salary can be set to zero")
    void testZeroSalary() {
        employee.setEmpSalary(0.0);
        assertEquals(0.0, employee.getEmpSalary());
    }

    @Test
    @DisplayName("Salary can handle large values")
    void testLargeSalary() {
        employee.setEmpSalary(9999999.99);
        assertEquals(9999999.99, employee.getEmpSalary(), 0.001);
    }

    @Test
    @DisplayName("Name fields accept empty strings")
    void testEmptyStringFields() {
        employee.setEmpName("");
        employee.setEmpMiddleName("");
        employee.setEmpSurname("");
        assertEquals("", employee.getEmpName());
        assertEquals("", employee.getEmpMiddleName());
        assertEquals("", employee.getEmpSurname());
    }

    @Test
    @DisplayName("All fields can be set and retrieved together")
    void testAllFieldsTogether() {
        employee.setEmpId(1);
        employee.setEmpName("Vivek");
        employee.setEmpMiddleName("Kumar");
        employee.setEmpSurname("Jaiswal");
        employee.setEmpAddress("Pune");
        employee.setEmpDepartment("IT");
        employee.setEmpSalary(95000.00);

        assertEquals(1, employee.getEmpId());
        assertEquals("Vivek", employee.getEmpName());
        assertEquals("Kumar", employee.getEmpMiddleName());
        assertEquals("Jaiswal", employee.getEmpSurname());
        assertEquals("Pune", employee.getEmpAddress());
        assertEquals("IT", employee.getEmpDepartment());
        assertEquals(95000.00, employee.getEmpSalary(), 0.001);
    }

    @Test
    @DisplayName("Employee class is annotated with @Entity")
    void testEntityAnnotation() {
        assertTrue(Employee.class.isAnnotationPresent(Entity.class));
    }

    @Test
    @DisplayName("empId field is annotated with @Id")
    void testIdAnnotation() throws NoSuchFieldException {
        Field empIdField = Employee.class.getDeclaredField("empId");
        assertTrue(empIdField.isAnnotationPresent(Id.class));
    }

    @Test
    @DisplayName("empId field uses IDENTITY generation strategy")
    void testGeneratedValueAnnotation() throws NoSuchFieldException {
        Field empIdField = Employee.class.getDeclaredField("empId");
        assertTrue(empIdField.isAnnotationPresent(GeneratedValue.class));
        GeneratedValue gv = empIdField.getAnnotation(GeneratedValue.class);
        assertEquals(GenerationType.IDENTITY, gv.strategy());
    }

    @Test
    @DisplayName("Fields can be updated after initial set")
    void testFieldUpdate() {
        employee.setEmpName("Original");
        employee.setEmpName("Updated");
        assertEquals("Updated", employee.getEmpName());
    }

    @Test
    @DisplayName("Null values can be set for string fields")
    void testNullValues() {
        employee.setEmpName("Test");
        employee.setEmpName(null);
        assertNull(employee.getEmpName());
    }
}
