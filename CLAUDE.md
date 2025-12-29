# CLAUDE.md - AI Assistant Instructions

## Project Overview

This is a **Spring Boot JPA Employee CRUD** application demonstrating database operations using JPA/Hibernate with MySQL.

## Tech Stack

- **Java 17** - Language
- **Spring Boot 3.2** - Framework
- **Spring Data JPA** - Data Access
- **Hibernate** - ORM
- **MySQL** - Production Database
- **H2** - Development/Test Database
- **Maven** - Build Tool

## Project Structure

```
src/main/java/com/example/employeecrud/
├── EmployeeCrudApplication.java    # Main class
├── controller/
│   └── EmployeeController.java     # REST endpoints
├── model/
│   └── Employee.java               # JPA Entity
├── repository/
│   └── EmployeeRepository.java     # JPA Repository
├── service/
│   ├── EmployeeService.java        # Interface
│   └── EmployeeServiceImpl.java    # Implementation
└── exception/
    ├── ResourceNotFoundException.java
    ├── DuplicateEmailException.java
    └── GlobalExceptionHandler.java
```

## Key Commands

```bash
# Build
mvn clean package

# Run with MySQL
mvn spring-boot:run

# Run with H2 (no MySQL needed)
mvn spring-boot:run -Dspring-boot.run.profiles=h2

# Run tests
mvn test
```

## API Base URL

All endpoints are prefixed with `/api/employees`

## Important Patterns

### Repository Layer
- Extends `JpaRepository<Employee, Long>`
- Custom queries use Spring Data JPA method naming convention
- JPQL queries with `@Query` annotation

### Service Layer
- Interface + Implementation pattern
- Constructor injection for dependencies
- `@Transactional` for write operations
- `@Transactional(readOnly = true)` for read operations

### Controller Layer
- `@RestController` + `@RequestMapping`
- `@Valid` for request body validation
- `ResponseEntity` for proper HTTP responses

### Exception Handling
- Custom exceptions with `@ResponseStatus`
- `@RestControllerAdvice` for global handling
- Consistent error response format

## Database Configuration

**MySQL** (default): Update `application.properties`
**H2** (dev): Use `-Dspring-boot.run.profiles=h2`

## Code Style

- Javadoc comments on all public methods
- Course reference comments where applicable
- Constructor injection (not field injection)
- Immutable DTOs where possible

## When Modifying This Project

1. Maintain existing package structure
2. Keep service interface/implementation separation
3. Add tests for new functionality
4. Update CHANGELOG.md
5. Follow existing naming conventions
