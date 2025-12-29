package com.example.employeecrud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Employee Entity class.
 *
 * This class represents the Employee entity which maps to the 'employees' table
 * in the database. JPA annotations are used for Object-Relational Mapping (ORM).
 *
 * Key JPA Annotations used:
 * - @Entity: Marks this class as a JPA entity (database table)
 * - @Table: Specifies the table name in the database
 * - @Id: Marks the primary key field
 * - @GeneratedValue: Specifies how the primary key is generated
 * - @Column: Customizes the column mapping (name, constraints)
 *
 * As discussed in the course:
 * - Every Hibernate/JPA entity MUST have at least one primary key (@Id)
 * - The entity class should have getter/setter methods
 * - A default constructor is required by JPA
 * - A parameterized constructor is useful for creating instances
 */
@Entity
@Table(name = "employees")
public class Employee {

    /**
     * Primary key for the Employee entity.
     * Uses IDENTITY strategy for auto-increment in MySQL.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Employee's first name.
     * Column name explicitly set to 'first_name'.
     */
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    /**
     * Employee's last name.
     * Column name explicitly set to 'last_name'.
     */
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    /**
     * Employee's email address.
     * Must be unique across all employees.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    /**
     * Employee's department.
     */
    @Column(name = "department", length = 100)
    private String department;

    /**
     * Employee's salary.
     */
    @Column(name = "salary")
    private Double salary;

    /**
     * Default constructor required by JPA.
     * JPA uses this constructor when creating entity instances from database rows.
     */
    public Employee() {
    }

    /**
     * Parameterized constructor for creating Employee instances.
     *
     * @param firstName  Employee's first name
     * @param lastName   Employee's last name
     * @param email      Employee's email address
     * @param department Employee's department
     * @param salary     Employee's salary
     */
    public Employee(String firstName, String lastName, String email, String department, Double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    /**
     * Full constructor including ID (useful for updates).
     */
    public Employee(Long id, String firstName, String lastName, String email, String department, Double salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    /**
     * toString method for printing Employee object details.
     * Useful for debugging and logging.
     */
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    /**
     * equals method for comparing Employee objects.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id != null && id.equals(employee.id);
    }

    /**
     * hashCode method for Employee objects.
     */
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
