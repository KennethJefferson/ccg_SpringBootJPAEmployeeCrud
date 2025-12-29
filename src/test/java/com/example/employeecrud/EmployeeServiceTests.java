package com.example.employeecrud;

import com.example.employeecrud.exception.DuplicateEmailException;
import com.example.employeecrud.exception.ResourceNotFoundException;
import com.example.employeecrud.model.Employee;
import com.example.employeecrud.repository.EmployeeRepository;
import com.example.employeecrud.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Service layer tests for Employee CRUD operations.
 */
@SpringBootTest
@ActiveProfiles("h2")
@Transactional
class EmployeeServiceTests {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee testEmployee;

    @BeforeEach
    void setUp() {
        // Clean up before each test
        employeeRepository.deleteAll();

        // Create a test employee
        testEmployee = new Employee(
                "John",
                "Doe",
                "john.doe@example.com",
                "Engineering",
                75000.0
        );
    }

    @Test
    @DisplayName("Should save a new employee successfully")
    void testSaveEmployee() {
        Employee savedEmployee = employeeService.saveEmployee(testEmployee);

        assertNotNull(savedEmployee.getId());
        assertEquals("John", savedEmployee.getFirstName());
        assertEquals("Doe", savedEmployee.getLastName());
        assertEquals("john.doe@example.com", savedEmployee.getEmail());
    }

    @Test
    @DisplayName("Should get all employees")
    void testGetAllEmployees() {
        employeeService.saveEmployee(testEmployee);
        employeeService.saveEmployee(new Employee("Jane", "Smith", "jane@example.com", "HR", 65000.0));

        List<Employee> employees = employeeService.getAllEmployees();

        assertEquals(2, employees.size());
    }

    @Test
    @DisplayName("Should get employee by ID")
    void testGetEmployeeById() {
        Employee savedEmployee = employeeService.saveEmployee(testEmployee);

        Employee foundEmployee = employeeService.getEmployeeById(savedEmployee.getId());

        assertEquals(savedEmployee.getId(), foundEmployee.getId());
        assertEquals("John", foundEmployee.getFirstName());
    }

    @Test
    @DisplayName("Should throw exception when employee not found")
    void testGetEmployeeByIdNotFound() {
        assertThrows(ResourceNotFoundException.class, () -> {
            employeeService.getEmployeeById(999L);
        });
    }

    @Test
    @DisplayName("Should update employee successfully")
    void testUpdateEmployee() {
        Employee savedEmployee = employeeService.saveEmployee(testEmployee);

        Employee updateDetails = new Employee(
                "John",
                "Updated",
                "john.updated@example.com",
                "Engineering",
                80000.0
        );

        Employee updatedEmployee = employeeService.updateEmployee(savedEmployee.getId(), updateDetails);

        assertEquals("Updated", updatedEmployee.getLastName());
        assertEquals("john.updated@example.com", updatedEmployee.getEmail());
        assertEquals(80000.0, updatedEmployee.getSalary());
    }

    @Test
    @DisplayName("Should delete employee successfully")
    void testDeleteEmployee() {
        Employee savedEmployee = employeeService.saveEmployee(testEmployee);
        Long employeeId = savedEmployee.getId();

        employeeService.deleteEmployee(employeeId);

        assertThrows(ResourceNotFoundException.class, () -> {
            employeeService.getEmployeeById(employeeId);
        });
    }

    @Test
    @DisplayName("Should throw exception on duplicate email")
    void testDuplicateEmail() {
        employeeService.saveEmployee(testEmployee);

        Employee duplicateEmployee = new Employee(
                "Jane",
                "Doe",
                "john.doe@example.com", // Same email
                "HR",
                60000.0
        );

        assertThrows(DuplicateEmailException.class, () -> {
            employeeService.saveEmployee(duplicateEmployee);
        });
    }

    @Test
    @DisplayName("Should find employees by department")
    void testFindByDepartment() {
        employeeService.saveEmployee(testEmployee);
        employeeService.saveEmployee(new Employee("Jane", "Smith", "jane@example.com", "Engineering", 65000.0));
        employeeService.saveEmployee(new Employee("Bob", "Brown", "bob@example.com", "HR", 55000.0));

        List<Employee> engineers = employeeService.getEmployeesByDepartment("Engineering");

        assertEquals(2, engineers.size());
    }

    @Test
    @DisplayName("Should search employees by name")
    void testSearchByName() {
        employeeService.saveEmployee(testEmployee);
        employeeService.saveEmployee(new Employee("John", "Smith", "jsmith@example.com", "HR", 55000.0));

        List<Employee> results = employeeService.searchEmployeesByName("John");

        assertEquals(2, results.size());
    }

    @Test
    @DisplayName("Should find employees by salary range")
    void testFindBySalaryRange() {
        employeeService.saveEmployee(testEmployee); // 75000
        employeeService.saveEmployee(new Employee("Jane", "Smith", "jane@example.com", "HR", 65000.0));
        employeeService.saveEmployee(new Employee("Bob", "Brown", "bob@example.com", "Finance", 90000.0));

        List<Employee> results = employeeService.getEmployeesBySalaryRange(60000.0, 80000.0);

        assertEquals(2, results.size());
    }
}
