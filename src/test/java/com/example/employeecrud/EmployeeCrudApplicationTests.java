package com.example.employeecrud;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Main application context test.
 * Verifies that the Spring Boot application context loads successfully.
 */
@SpringBootTest
@ActiveProfiles("h2")
class EmployeeCrudApplicationTests {

    @Test
    void contextLoads() {
        // This test verifies that the application context loads successfully
    }
}
