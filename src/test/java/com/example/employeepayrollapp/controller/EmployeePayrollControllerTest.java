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
 * UC4: Employee Payroll Controller Tests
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

    // Test GET all employees endpoint returns success message
    @Test
    void givenGetEmployeesRequest_whenInvoked_thenReturnsOk() throws Exception {

        // Perform GET request on the base employee endpoint
        mockMvc.perform(get("/employeepayrollservice/"))

        // Verify HTTP 200 status and success response body
                .andExpect(status().isOk())
                .andExpect(content().string("GET Request Successful"));
    }

    // Test GET employee by ID endpoint returns the requested ID
    @Test
    void givenGetEmployeeByIdRequest_whenInvoked_thenReturnsId() throws Exception {

        // Perform GET request with a valid employee ID
        mockMvc.perform(get("/employeepayrollservice/get/1"))

        // Verify HTTP 200 status and body containing the ID
                .andExpect(status().isOk())
                .andExpect(content().string("GET Employee with ID: 1"));
    }

    // Test POST create employee endpoint delegates to service and returns EmployeePayrollData
    @Test
    void givenCreateEmployeeRequest_whenInvoked_thenReturnsEmployee() throws Exception {

        // Perform POST request with an EmployeeDTO request body
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":50000}"))

        // Verify HTTP 200 status and body containing the employee name
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hemang")));
    }

    // Test PUT update employee endpoint delegates to service and returns EmployeePayrollData
    @Test
    void givenUpdateEmployeeRequest_whenInvoked_thenReturnsEmployee() throws Exception {

        // Perform PUT request with an EmployeeDTO request body
        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType("application/json")
                        .content("{\"name\":\"Hemang\",\"salary\":70000}"))

        // Verify HTTP 200 status and body containing the updated salary
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("70000")));
    }

    // Test DELETE employee endpoint accepts an ID path variable
    @Test
    void givenDeleteEmployeeRequest_whenInvoked_thenReturnsOk() throws Exception {

        // Perform DELETE request with an employee ID
        mockMvc.perform(delete("/employeepayrollservice/delete/1"))

        // Verify HTTP 200 status and confirmation in response body
                .andExpect(status().isOk())
                .andExpect(content().string("DELETE Request Successful: 1"));
    }
}
