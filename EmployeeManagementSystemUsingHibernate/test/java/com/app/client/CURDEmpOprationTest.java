package com.app.client;

import com.app.model.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

import hibernateUtil.HibernateUtil;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the CURDEmpOpration class.
 * Uses Mockito to mock Hibernate Session and SessionFactory dependencies.
 */
@ExtendWith(MockitoExtension.class)
class CURDEmpOprationTest {

    @Mock
    private SessionFactory mockSessionFactory;

    @Mock
    private Session mockSession;

    @Mock
    private Transaction mockTransaction;

    private CURDEmpOpration curdEmpOpration;

    @BeforeEach
    void setUp() throws Exception {
        // Create instance with mocked dependencies using reflection
        try (MockedStatic<HibernateUtil> mockedStatic = mockStatic(HibernateUtil.class)) {
            mockedStatic.when(HibernateUtil::getSessionFactory).thenReturn(mockSessionFactory);
            when(mockSessionFactory.openSession()).thenReturn(mockSession);
            curdEmpOpration = new CURDEmpOpration();
        }

        // Inject mocked session and factory via reflection
        Field sfField = CURDEmpOpration.class.getDeclaredField("sf");
        sfField.setAccessible(true);
        sfField.set(curdEmpOpration, mockSessionFactory);

        Field sessionField = CURDEmpOpration.class.getDeclaredField("session");
        sessionField.setAccessible(true);
        sessionField.set(curdEmpOpration, mockSession);
    }

    @Test
    @DisplayName("CURDEmpOpration class has insertValue method")
    void testInsertValueMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("insertValue");
        assertNotNull(method);
        assertEquals(void.class, method.getReturnType());
    }

    @Test
    @DisplayName("CURDEmpOpration class has deleteValue method")
    void testDeleteValueMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("deleteValue");
        assertNotNull(method);
        assertEquals(void.class, method.getReturnType());
    }

    @Test
    @DisplayName("CURDEmpOpration class has updateValue method")
    void testUpdateValueMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("updateValue");
        assertNotNull(method);
        assertEquals(void.class, method.getReturnType());
    }

    @Test
    @DisplayName("CURDEmpOpration class has retriveValue method")
    void testRetriveValueMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("retriveValue");
        assertNotNull(method);
        assertEquals(void.class, method.getReturnType());
    }

    @Test
    @DisplayName("CURDEmpOpration class has menu method")
    void testMenuMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("menu");
        assertNotNull(method);
        assertEquals(void.class, method.getReturnType());
    }

    @Test
    @DisplayName("CURDEmpOpration has main method")
    void testMainMethodExists() throws NoSuchMethodException {
        Method method = CURDEmpOpration.class.getMethod("main", String[].class);
        assertNotNull(method);
    }

    @Test
    @DisplayName("insertValue persists employees and commits transaction")
    void testInsertValue() throws Exception {
        when(mockSession.beginTransaction()).thenReturn(mockTransaction);

        curdEmpOpration.insertValue();

        // Verify that persist was called 5 times (one for each employee)
        verify(mockSession, times(5)).persist(any(Employee.class));
        // Verify transaction was committed 5 times
        verify(mockTransaction, times(5)).commit();
        // Verify session and factory were closed
        verify(mockSession).close();
        verify(mockSessionFactory).close();
    }

    @Test
    @DisplayName("deleteValue removes employee and commits transaction")
    void testDeleteValue() throws Exception {
        // Provide input via Scanner
        String input = "1\n";
        java.io.InputStream originalIn = System.in;
        System.setIn(new java.io.ByteArrayInputStream(input.getBytes()));

        // Reset the static scanner to use new System.in
        Field scField = CURDEmpOpration.class.getDeclaredField("sc");
        scField.setAccessible(true);
        scField.set(null, new java.util.Scanner(System.in));

        when(mockSession.beginTransaction()).thenReturn(mockTransaction);

        curdEmpOpration.deleteValue();

        verify(mockSession).delete(any(Employee.class));
        verify(mockTransaction).commit();
        verify(mockSession).close();
        verify(mockSessionFactory).close();

        System.setIn(originalIn);
    }

    @Test
    @DisplayName("updateValue updates employee fields and commits transaction")
    void testUpdateValue() throws Exception {
        String input = "1\nJohn\nMichael\nDoe\nNewYork\nIT\n90000.0\n";
        java.io.InputStream originalIn = System.in;
        System.setIn(new java.io.ByteArrayInputStream(input.getBytes()));

        Field scField = CURDEmpOpration.class.getDeclaredField("sc");
        scField.setAccessible(true);
        scField.set(null, new java.util.Scanner(System.in));

        when(mockSession.beginTransaction()).thenReturn(mockTransaction);

        curdEmpOpration.updateValue();

        verify(mockSession).update(any(Employee.class));
        verify(mockTransaction).commit();
        verify(mockSession).close();
        verify(mockSessionFactory).close();

        System.setIn(originalIn);
    }

    @Test
    @DisplayName("retriveValue retrieves employees by ID range")
    void testRetriveValue() throws Exception {
        // Mock session.get to return an Employee for some IDs
        Employee mockEmployee = new Employee();
        mockEmployee.setEmpId(1);
        mockEmployee.setEmpName("Test");
        mockEmployee.setEmpMiddleName("Middle");
        mockEmployee.setEmpSurname("User");
        mockEmployee.setEmpAddress("TestCity");
        mockEmployee.setEmpDepartment("TestDept");
        mockEmployee.setEmpSalary(50000.0);

        when(mockSession.get(Employee.class, 1)).thenReturn(mockEmployee);
        when(mockSession.get(Employee.class, 2)).thenReturn(null);

        curdEmpOpration.retriveValue();

        // Verify session.get was called 10 times (for IDs 1-10)
        verify(mockSession, times(10)).get(eq(Employee.class), anyInt());
    }

    @Test
    @DisplayName("Employee list is initialized as empty ArrayList")
    void testEmployeeListInitialization() throws Exception {
        Field listField = CURDEmpOpration.class.getDeclaredField("list");
        listField.setAccessible(true);
        List<?> list = (List<?>) listField.get(curdEmpOpration);
        assertNotNull(list);
        assertTrue(list.isEmpty());
    }

    @Test
    @DisplayName("Employee instance is initialized in CURDEmpOpration")
    void testEmployeeInstanceInitialization() throws Exception {
        Field empField = CURDEmpOpration.class.getDeclaredField("emp");
        empField.setAccessible(true);
        Employee emp = (Employee) empField.get(curdEmpOpration);
        assertNotNull(emp);
    }

    @Test
    @DisplayName("insertValue creates exactly 5 employees with correct data")
    void testInsertValueEmployeeData() throws Exception {
        when(mockSession.beginTransaction()).thenReturn(mockTransaction);

        curdEmpOpration.insertValue();

        // Capture the persisted employees
        var captor = org.mockito.ArgumentCaptor.forClass(Employee.class);
        verify(mockSession, times(5)).persist(captor.capture());

        List<Employee> capturedEmployees = captor.getAllValues();
        assertEquals(5, capturedEmployees.size());

        // Verify first employee data
        assertEquals("Manav", capturedEmployees.get(0).getEmpName());
        assertEquals("Ramesh", capturedEmployees.get(0).getEmpMiddleName());
        assertEquals("Pethe", capturedEmployees.get(0).getEmpSurname());
        assertEquals("Pune", capturedEmployees.get(0).getEmpAddress());
        assertEquals("IT", capturedEmployees.get(0).getEmpDepartment());
        assertEquals(85000.75, capturedEmployees.get(0).getEmpSalary(), 0.01);

        // Verify last employee data
        assertEquals("Amit", capturedEmployees.get(4).getEmpName());
        assertEquals("Operations", capturedEmployees.get(4).getEmpDepartment());
    }
}
