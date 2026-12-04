package com.example.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Author: Hemang
 * Date: 13-11-2026
 *
 * UC3: Employee DTO Tests
 * Tests constructors, getters, setters and boundary values of EmployeeDTO.
 */

class EmployeeDTOTest {

    // Test parameterized constructor sets name and salary
    @Test
    void givenEmployeeDetails_whenCreated_thenReturnEmployeeDetails() {

        EmployeeDTO employeeDTO = new EmployeeDTO("Hemang", 50000);

        assertEquals("Hemang", employeeDTO.getName());
        assertEquals(50000, employeeDTO.getSalary());
    }

    // Test default constructor leaves fields at their defaults
    @Test
    void givenDefaultConstructor_whenNoArgs_thenFieldsAreDefault() {

        EmployeeDTO employeeDTO = new EmployeeDTO();

        assertNull(employeeDTO.getName());
        assertEquals(0.0, employeeDTO.getSalary());
    }

    // Test setters update the DTO fields
    @Test
    void givenEmployeeDTO_whenUsingSetters_thenUpdateEmployeeDetails() {

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setName("Rahul");
        employeeDTO.setSalary(60000);

        assertEquals("Rahul", employeeDTO.getName());
        assertEquals(60000, employeeDTO.getSalary());
    }

    // Test name getter returns the value set by the setter
    @Test
    void givenName_whenSetName_thenGetterReturnsUpdatedName() {

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("Hemang");

        assertEquals("Hemang", employeeDTO.getName());
    }

    // Test salary getter returns the value set by the setter
    @Test
    void givenSalary_whenSetSalary_thenGetterReturnsUpdatedSalary() {

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setSalary(75000.5);

        assertEquals(75000.5, employeeDTO.getSalary());
    }

    // Test boundary: zero salary is accepted
    @Test
    void givenZeroSalary_whenSet_thenAcceptsBoundaryValue() {

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setSalary(0.0);

        assertEquals(0.0, employeeDTO.getSalary());
    }
}
