package com.example.employeepayrollapp.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.employeepayrollapp.service.EmployeePayrollService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/*
 * Author: Hemang
 * Date: 13-11-2026
 *
 * UC5: Employee Payroll Controller Tests
 * Tests the REST endpoints exposed by EmployeePayrollController using standalone MockMvc.
 */

class EmployeePayrollControllerTest {

    // MockMvc to perform HTTP requests against the controller without a full application context
    private MockMvc mockMvc;

    // Initialize MockMvc with the controller wired to a real service instance
    @BeforeEach
    void setUp() {

        // Build MockMvc from the controller injected with the service
        mockMvc = MockMvcBuilders.standaloneSetup(
                new EmployeePayrollController(new EmployeePayrollService())
        ).build();
    }

    // Test GET all employees endpoint returns an empty list initially
    @Test
    void givenGetEmployeesRequest_whenInvoked_thenReturnsOk() throws Exception {

        // Perform GET request on the base employee endpoint
        mockMvc.perform(get("/employeepayrollservice/"))

        // Verify HTTP 200 status and empty JSON array body
                .andExpect(status().isOk())
                .andExpect(content().string("[]"));
    }

    // Test POST create employee endpoint returns created status and employee body
    @Test
    void givenCreateEmployeeRequest_whenInvoked_thenReturnsCreated() throws Exception {

        // Perform POST request with an EmployeeDTO request body
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":50000}"))

        // Verify HTTP 201 status and body containing the employee name
                .andExpect(status().isCreated())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hemang")));
    }

    // Test GET employee by ID endpoint returns the employee when it exists
    @Test
    void givenExistingEmployeeId_whenGetEmployeeById_thenReturnsEmployee() throws Exception {

        // Create an employee so it can be retrieved (receives id 1 on a fresh service)
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":50000}"));

        // Perform GET request with the created employee's ID
        mockMvc.perform(get("/employeepayrollservice/get/1"))

        // Verify HTTP 200 status and body containing the employee name
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hemang")));
    }

    // Test PUT update employee endpoint returns the updated employee
    @Test
    void givenExistingEmployeeId_whenUpdateEmployee_thenReturnsUpdated() throws Exception {

        // Create an employee first (receives id 1 on a fresh service)
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":50000}"));

        // Perform PUT request with updated details
        mockMvc.perform(put("/employeepayrollservice/update/1")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":70000}"))

        // Verify HTTP 200 status and body containing the updated salary
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("70000")));
    }

    // Test DELETE employee endpoint removes the employee
    @Test
    void givenExistingEmployeeId_whenDeleteEmployee_thenReturnsOk() throws Exception {

        // Create an employee first (receives id 1 on a fresh service)
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":50000}"));

        // Perform DELETE request with the employee ID
        mockMvc.perform(delete("/employeepayrollservice/delete/1"))

        // Verify HTTP 200 status and deletion confirmation
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Employee deleted successfully: 1")));
    }

    // Test GET employee by ID endpoint returns not found when missing
    @Test
    void givenMissingEmployeeId_whenGetEmployeeById_thenReturnsNotFound() throws Exception {

        // Perform GET request with a non-existent employee ID
        mockMvc.perform(get("/employeepayrollservice/get/999"))

        // Verify HTTP 404 status
                .andExpect(status().isNotFound());
    }
}
