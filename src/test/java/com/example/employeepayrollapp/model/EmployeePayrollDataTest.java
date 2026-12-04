package com.example.employeepayrollapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Author: Hemang
 * Date: 13-11-2026
 *
 * UC3: Employee Payroll Model Tests
 * Tests constructors, getters, setters and boundary values of EmployeePayrollData.
 */

class EmployeePayrollDataTest {

    // Test parameterized constructor sets name and salary
    @Test
    void givenEmployeeDetails_whenCreated_thenReturnEmployeeDetails() {

        EmployeePayrollData employee =
                new EmployeePayrollData("Hemang", 50000);

        assertEquals("Hemang", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    // Test default constructor leaves fields at their defaults
    @Test
    void givenDefaultConstructor_whenNoArgs_thenFieldsAreDefault() {

        EmployeePayrollData employee = new EmployeePayrollData();

        assertNull(employee.getName());
        assertEquals(0.0, employee.getSalary());
    }

    // Test setters update the model fields
    @Test
    void givenEmployee_whenUsingSetters_thenUpdateEmployeeDetails() {

        EmployeePayrollData employee = new EmployeePayrollData();

        employee.setName("Rahul");
        employee.setSalary(60000);

        assertEquals("Rahul", employee.getName());
        assertEquals(60000, employee.getSalary());
    }

    // Test name getter returns the value set by the setter
    @Test
    void givenName_whenSetName_thenGetterReturnsUpdatedName() {

        EmployeePayrollData employee = new EmployeePayrollData();
        employee.setName("Hemang");

        assertEquals("Hemang", employee.getName());
    }

    // Test salary getter returns the value set by the setter
    @Test
    void givenSalary_whenSetSalary_thenGetterReturnsUpdatedSalary() {

        EmployeePayrollData employee = new EmployeePayrollData();
        employee.setSalary(75000.5);

        assertEquals(75000.5, employee.getSalary());
    }

    // Test boundary: zero salary is accepted
    @Test
    void givenZeroSalary_whenSet_thenAcceptsBoundaryValue() {

        EmployeePayrollData employee = new EmployeePayrollData();
        employee.setSalary(0.0);

        assertEquals(0.0, employee.getSalary());
    }
}
