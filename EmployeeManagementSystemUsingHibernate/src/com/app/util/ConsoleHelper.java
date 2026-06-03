package com.app.util;

import com.app.model.Employee;

/**
 * Shared console-output helpers used across the application.
 * Keeps formatting constants and display logic in one place.
 */
public class ConsoleHelper {

    public static final String SEPARATOR = "==============================";

    public static void printSeparator() {
        System.out.println(SEPARATOR);
    }

    /**
     * Prints the details of a single employee, wrapped in separators.
     */
    public static void printEmployeeDetails(Employee e) {
        printSeparator();
        System.out.println(e);
    }
}
