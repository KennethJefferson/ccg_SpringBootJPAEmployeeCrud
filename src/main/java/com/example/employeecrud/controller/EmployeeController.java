package com.example.employeecrud.controller;

import com.example.employeecrud.model.Employee;
import com.example.employeecrud.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Employee REST Controller.
 *
 * This controller handles all HTTP requests for employee operations.
 * As discussed in the course:
 * - @RestController annotation marks this as a REST API controller
 * - @RequestMapping defines the base URL path ("/api/employees")
 * - EmployeeService is injected via constructor injection
 *
 * CRUD Operations mapping:
 * - POST   /api/employees         -> Create new employee
 * - GET    /api/employees         -> Get all employees
 * - GET    /api/employees/{id}    -> Get employee by ID
 * - PUT    /api/employees/{id}    -> Update employee
 * - DELETE /api/employees/{id}    -> Delete employee
 *
 * From the course: "any API URL that starts from API employee will be taken
 * up as an employee's request"
 */
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*") // Allow cross-origin requests for development
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Constructor injection for EmployeeService.
     * As discussed in the course, this is the preferred way for dependency injection.
     *
     * @param employeeService The employee service
     */
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ==================== BASIC CRUD OPERATIONS ====================

    /**
     * Create a new employee.
     * POST /api/employees
     *
     * @param employee The employee data from request body
     * @return The created employee with 201 CREATED status
     */
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        Employee savedEmployee = employeeService.saveEmployee(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    /**
     * Get all employees.
     * GET /api/employees
     *
     * @return List of all employees
     */
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * Get employee by ID.
     * GET /api/employees/{id}
     *
     * @param id The employee ID from URL path
     * @return The employee if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    /**
     * Update an existing employee.
     * PUT /api/employees/{id}
     *
     * As discussed in the course: "put mapping will take an ID if the object is found
     * it will update otherwise say resource not found"
     *
     * @param id              The employee ID from URL path
     * @param employeeDetails The updated employee data from request body
     * @return The updated employee
     */
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employeeDetails) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
        return ResponseEntity.ok(updatedEmployee);
    }

    /**
     * Delete an employee.
     * DELETE /api/employees/{id}
     *
     * As discussed in the course: "delete will actually delete the object on the basis
     * of ID and will print a message employee deleted successfully"
     *
     * @param id The employee ID from URL path
     * @return Success message
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Employee deleted successfully");
        response.put("id", id.toString());

        return ResponseEntity.ok(response);
    }

    // ==================== ADDITIONAL SEARCH OPERATIONS ====================

    /**
     * Search employees by name.
     * GET /api/employees/search?name={name}
     *
     * @param name The name to search for
     * @return List of matching employees
     */
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployees(@RequestParam String name) {
        List<Employee> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(employees);
    }

    /**
     * Get employees by department.
     * GET /api/employees/department/{department}
     *
     * @param department The department name
     * @return List of employees in the department
     */
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(employees);
    }

    /**
     * Get employees by email.
     * GET /api/employees/email/{email}
     *
     * @param email The employee email
     * @return The employee if found
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<Employee> getEmployeeByEmail(@PathVariable String email) {
        return employeeService.getEmployeeByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get employees by salary range.
     * GET /api/employees/salary?min={min}&max={max}
     *
     * @param min Minimum salary
     * @param max Maximum salary
     * @return List of employees within the salary range
     */
    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getEmployeesBySalaryRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(min, max);
        return ResponseEntity.ok(employees);
    }

    /**
     * Get all distinct departments.
     * GET /api/employees/departments
     *
     * @return List of department names
     */
    @GetMapping("/departments")
    public ResponseEntity<List<String>> getAllDepartments() {
        List<String> departments = employeeService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    /**
     * Get employee count by department.
     * GET /api/employees/count/{department}
     *
     * @param department The department name
     * @return Count of employees in department
     */
    @GetMapping("/count/{department}")
    public ResponseEntity<Map<String, Object>> getEmployeeCountByDepartment(@PathVariable String department) {
        Long count = employeeService.countEmployeesInDepartment(department);

        Map<String, Object> response = new HashMap<>();
        response.put("department", department);
        response.put("employeeCount", count);

        return ResponseEntity.ok(response);
    }

    /**
     * Check if email is available.
     * GET /api/employees/check-email?email={email}
     *
     * @param email The email to check
     * @return Availability status
     */
    @GetMapping("/check-email")
    public ResponseEntity<Map<String, Object>> checkEmailAvailability(@RequestParam String email) {
        boolean isTaken = employeeService.isEmailTaken(email);

        Map<String, Object> response = new HashMap<>();
        response.put("email", email);
        response.put("available", !isTaken);

        return ResponseEntity.ok(response);
    }
}
