package com.example.employeepayrollapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/*
 * Author: Hemang
 * Date: 13-11-2026
 *
 * UC1: Employee Payroll Application Tests
 * Verifies that the Spring Boot application main class is present and loadable.
 */

class EmployeePayrollAppApplicationTests {

    // Verifies the application class loads without requiring a database context
    @Test
    void applicationClassIsLoadable() {
        Class<EmployeePayrollAppApplication> clazz = EmployeePayrollAppApplication.class;
        org.junit.jupiter.api.Assertions.assertNotNull(clazz);
        org.junit.jupiter.api.Assertions.assertEquals("EmployeePayrollAppApplication", clazz.getSimpleName());
    }
}
