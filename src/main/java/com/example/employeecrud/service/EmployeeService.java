package com.example.employeecrud.service;

import com.example.employeecrud.model.Employee;

import java.util.List;
import java.util.Optional;

/**
 * Employee Service Interface.
 *
 * This interface defines the contract for Employee service operations.
 * As discussed in the course, we create service interfaces to:
 * - Define the contract for business logic
 * - Enable loose coupling between layers
 * - Support dependency injection
 * - Facilitate unit testing with mock implementations
 *
 * The five common CRUD methods as mentioned in the course:
 * 1. saveEmployee - Create a new employee
 * 2. getAllEmployees - Read all employees
 * 3. getEmployeeById - Read a specific employee
 * 4. updateEmployee - Update an existing employee
 * 5. deleteEmployee - Delete an employee
 */
public interface EmployeeService {

    /**
     * Save a new employee to the database.
     *
     * @param employee The employee object to save
     * @return The saved employee with generated ID
     */
    Employee saveEmployee(Employee employee);

    /**
     * Retrieve all employees from the database.
     *
     * @return List of all employees
     */
    List<Employee> getAllEmployees();

    /**
     * Retrieve an employee by their ID.
     *
     * @param id The employee's ID
     * @return The employee if found
     * @throws com.example.employeecrud.exception.ResourceNotFoundException if employee not found
     */
    Employee getEmployeeById(Long id);

    /**
     * Update an existing employee.
     *
     * @param id              The ID of the employee to update
     * @param employeeDetails The updated employee details
     * @return The updated employee
     * @throws com.example.employeecrud.exception.ResourceNotFoundException if employee not found
     */
    Employee updateEmployee(Long id, Employee employeeDetails);

    /**
     * Delete an employee by their ID.
     *
     * @param id The ID of the employee to delete
     * @throws com.example.employeecrud.exception.ResourceNotFoundException if employee not found
     */
    void deleteEmployee(Long id);

    // Additional service methods for extended functionality

    /**
     * Find an employee by email address.
     *
     * @param email The employee's email
     * @return Optional containing the employee if found
     */
    Optional<Employee> getEmployeeByEmail(String email);

    /**
     * Find employees by department.
     *
     * @param department The department name
     * @return List of employees in the department
     */
    List<Employee> getEmployeesByDepartment(String department);

    /**
     * Search employees by name (first or last).
     *
     * @param name The name to search for
     * @return List of matching employees
     */
    List<Employee> searchEmployeesByName(String name);

    /**
     * Find employees with salary in a given range.
     *
     * @param minSalary Minimum salary
     * @param maxSalary Maximum salary
     * @return List of employees within salary range
     */
    List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary);

    /**
     * Get all distinct departments.
     *
     * @return List of department names
     */
    List<String> getAllDepartments();

    /**
     * Count employees in a department.
     *
     * @param department Department name
     * @return Count of employees
     */
    Long countEmployeesInDepartment(String department);

    /**
     * Check if an email is already taken.
     *
     * @param email Email to check
     * @return true if email exists, false otherwise
     */
    boolean isEmailTaken(String email);
}
