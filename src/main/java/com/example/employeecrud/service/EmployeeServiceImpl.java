package com.example.employeecrud.service;

import com.example.employeecrud.exception.DuplicateEmailException;
import com.example.employeecrud.exception.ResourceNotFoundException;
import com.example.employeecrud.model.Employee;
import com.example.employeecrud.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Employee Service Implementation.
 *
 * This class implements the EmployeeService interface and provides
 * the actual business logic for employee operations.
 *
 * As discussed in the course:
 * - The @Service annotation marks this class as a Spring service component
 * - The EmployeeRepository is injected via constructor injection
 * - JPA Repository methods handle the database operations implicitly
 * - No need to write CRUD operations or queries - JPA handles them!
 *
 * Key points from the course:
 * - "The beauty of JPA you might have seen in the repository that you do not need to
 *    write down any CRUD operations or query. The queries are handled implicitly
 *    with the help of the ORM and the JPA persistence API integration."
 */
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    /**
     * Constructor injection for EmployeeRepository.
     * As discussed in the course, this is the recommended way to inject dependencies.
     *
     * @param employeeRepository The employee repository
     */
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Save a new employee.
     * Uses the JPA Repository's save() method.
     *
     * @param employee The employee to save
     * @return The saved employee with generated ID
     */
    @Override
    public Employee saveEmployee(Employee employee) {
        // Check for duplicate email
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new DuplicateEmailException(employee.getEmail());
        }
        return employeeRepository.save(employee);
    }

    /**
     * Get all employees.
     * Uses the JPA Repository's findAll() method.
     *
     * @return List of all employees
     */
    @Override
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Get employee by ID.
     * Uses the JPA Repository's findById() method.
     * Throws ResourceNotFoundException if employee not found.
     *
     * @param id The employee ID
     * @return The employee
     */
    @Override
    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));
    }

    /**
     * Update an existing employee.
     * First finds the employee, then updates the fields and saves.
     *
     * @param id              The employee ID to update
     * @param employeeDetails The new employee details
     * @return The updated employee
     */
    @Override
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        // Find existing employee or throw exception
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));

        // Check if email is being changed and if new email already exists
        if (!existingEmployee.getEmail().equals(employeeDetails.getEmail()) &&
            employeeRepository.existsByEmail(employeeDetails.getEmail())) {
            throw new DuplicateEmailException(employeeDetails.getEmail());
        }

        // Update fields
        existingEmployee.setFirstName(employeeDetails.getFirstName());
        existingEmployee.setLastName(employeeDetails.getLastName());
        existingEmployee.setEmail(employeeDetails.getEmail());
        existingEmployee.setDepartment(employeeDetails.getDepartment());
        existingEmployee.setSalary(employeeDetails.getSalary());

        // Save and return updated employee
        return employeeRepository.save(existingEmployee);
    }

    /**
     * Delete an employee by ID.
     * Uses the JPA Repository's deleteById() method.
     *
     * @param id The employee ID to delete
     */
    @Override
    public void deleteEmployee(Long id) {
        // Check if employee exists before deleting
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));

        employeeRepository.delete(employee);
    }

    /**
     * Get employee by email.
     *
     * @param email The employee email
     * @return Optional containing employee if found
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    /**
     * Get employees by department.
     *
     * @param department The department name
     * @return List of employees in the department
     */
    @Override
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    /**
     * Search employees by name.
     *
     * @param name The name to search for
     * @return List of matching employees
     */
    @Override
    @Transactional(readOnly = true)
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.searchByName(name);
    }

    /**
     * Get employees within a salary range.
     *
     * @param minSalary Minimum salary
     * @param maxSalary Maximum salary
     * @return List of employees within the range
     */
    @Override
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary);
    }

    /**
     * Get all distinct departments.
     *
     * @return List of department names
     */
    @Override
    @Transactional(readOnly = true)
    public List<String> getAllDepartments() {
        return employeeRepository.findDistinctDepartments();
    }

    /**
     * Count employees in a department.
     *
     * @param department Department name
     * @return Employee count
     */
    @Override
    @Transactional(readOnly = true)
    public Long countEmployeesInDepartment(String department) {
        return employeeRepository.countByDepartment(department);
    }

    /**
     * Check if email is already taken.
     *
     * @param email Email to check
     * @return true if email exists
     */
    @Override
    @Transactional(readOnly = true)
    public boolean isEmailTaken(String email) {
        return employeeRepository.existsByEmail(email);
    }
}
