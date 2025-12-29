package com.example.employeecrud.repository;

import com.example.employeecrud.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Employee Repository Interface.
 *
 * This interface extends JpaRepository which provides all the basic CRUD operations
 * without requiring us to write any implementation code. This is the beauty of Spring Data JPA!
 *
 * JpaRepository<Employee, Long> takes two type parameters:
 * - Employee: The entity type this repository manages
 * - Long: The type of the entity's primary key (ID)
 *
 * As discussed in the course:
 * - JPA Repository provides built-in methods like save(), findById(), findAll(), deleteById()
 * - The queries are handled implicitly by the ORM and JPA Persistence API
 * - You can add custom query methods by following Spring Data JPA naming conventions
 *
 * Inherited methods from JpaRepository include:
 * - save(S entity): Saves an entity
 * - findById(ID id): Finds entity by ID
 * - findAll(): Returns all entities
 * - count(): Returns the number of entities
 * - deleteById(ID id): Deletes entity by ID
 * - existsById(ID id): Checks if entity exists by ID
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Find employee by email address.
     * Spring Data JPA automatically generates the query based on the method name.
     *
     * @param email Employee's email address
     * @return Optional containing the employee if found
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Find employees by department.
     *
     * @param department Department name
     * @return List of employees in the specified department
     */
    List<Employee> findByDepartment(String department);

    /**
     * Find employees by first name (case-insensitive).
     *
     * @param firstName Employee's first name
     * @return List of employees with matching first name
     */
    List<Employee> findByFirstNameIgnoreCase(String firstName);

    /**
     * Find employees by last name (case-insensitive).
     *
     * @param lastName Employee's last name
     * @return List of employees with matching last name
     */
    List<Employee> findByLastNameIgnoreCase(String lastName);

    /**
     * Find employees by first name and last name.
     *
     * @param firstName Employee's first name
     * @param lastName  Employee's last name
     * @return List of employees matching both names
     */
    List<Employee> findByFirstNameAndLastName(String firstName, String lastName);

    /**
     * Find employees with salary greater than specified amount.
     *
     * @param salary Minimum salary threshold
     * @return List of employees with salary above threshold
     */
    List<Employee> findBySalaryGreaterThan(Double salary);

    /**
     * Find employees with salary less than specified amount.
     *
     * @param salary Maximum salary threshold
     * @return List of employees with salary below threshold
     */
    List<Employee> findBySalaryLessThan(Double salary);

    /**
     * Find employees with salary between specified range.
     *
     * @param minSalary Minimum salary
     * @param maxSalary Maximum salary
     * @return List of employees with salary in range
     */
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);

    /**
     * Find employees whose first name contains the specified string.
     *
     * @param name Partial name to search for
     * @return List of employees matching the search criteria
     */
    List<Employee> findByFirstNameContainingIgnoreCase(String name);

    /**
     * Check if an employee exists with the given email.
     *
     * @param email Email to check
     * @return true if employee exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Custom JPQL query to find employees by department with sorting.
     *
     * @param department Department name
     * @return List of employees sorted by last name
     */
    @Query("SELECT e FROM Employee e WHERE e.department = :department ORDER BY e.lastName ASC")
    List<Employee> findByDepartmentSortedByName(@Param("department") String department);

    /**
     * Custom JPQL query to search employees by name (first or last).
     *
     * @param name Name to search for
     * @return List of employees matching the search
     */
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) " +
           "OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);

    /**
     * Custom query to count employees by department.
     *
     * @param department Department name
     * @return Count of employees in department
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department = :department")
    Long countByDepartment(@Param("department") String department);

    /**
     * Custom query to find distinct departments.
     *
     * @return List of distinct department names
     */
    @Query("SELECT DISTINCT e.department FROM Employee e WHERE e.department IS NOT NULL")
    List<String> findDistinctDepartments();
}
