package com.example.employeepayrollapp;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Author: Hemang
 * Date: 13-11-2026
 *
 * UC2: Database Configuration Tests
 * Verifies that the MySQL datasource properties are configured in application.properties.
 */

class DatabaseConfigurationTest {

    // Loads application.properties from the classpath
    private Properties loadApplicationProperties() throws IOException {

        Properties properties = new Properties();
        try (InputStream input =
                 getClass().getClassLoader().getResourceAsStream("application.properties")) {

            // Assert that the application.properties file is present on the classpath
            assertNotNull(input, "application.properties not found on classpath");
            properties.load(input);
        }
        return properties;
    }

    // Test that the MySQL datasource URL is configured
    @Test
    void givenApplicationProperties_whenLoaded_thenDatasourceUrlIsConfigured() throws Exception {

        Properties properties = loadApplicationProperties();

        // Verify the datasource URL points to the payroll_service database
        assertEquals("jdbc:mysql://localhost:3306/payroll_service",
                properties.getProperty("spring.datasource.url"));
    }

    // Test that the MySQL JDBC driver class is configured
    @Test
    void givenApplicationProperties_whenLoaded_thenDriverClassIsConfigured() throws Exception {

        Properties properties = loadApplicationProperties();

        // Verify the MySQL Connector/J driver class name is set
        assertEquals("com.mysql.cj.jdbc.Driver",
                properties.getProperty("spring.datasource.driver-class-name"));
    }

    // Test that Hibernate DDL auto is set to update
    @Test
    void givenApplicationProperties_whenLoaded_thenHibernateDdlAutoIsUpdate() throws Exception {

        Properties properties = loadApplicationProperties();

        // Verify schema updates are handled automatically by Hibernate
        assertEquals("update", properties.getProperty("spring.jpa.hibernate.ddl-auto"));
    }

    // Test that SQL logging is enabled
    @Test
    void givenApplicationProperties_whenLoaded_thenShowSqlIsEnabled() throws Exception {

        Properties properties = loadApplicationProperties();

        // Verify SQL statements are logged for debugging
        assertEquals("true", properties.getProperty("spring.jpa.show-sql"));
    }

    // Test that the datasource username has a default value
    @Test
    void givenApplicationProperties_whenLoaded_thenUsernameHasDefault() throws Exception {

        Properties properties = loadApplicationProperties();

        // Verify the default database username is root
        assertEquals("${DB_USERNAME:root}", properties.getProperty("spring.datasource.username"));
    }
}
