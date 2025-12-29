# Spring Boot JPA Employee CRUD Application

A full-stack Spring Boot application demonstrating JPA/Hibernate integration with MySQL for complete CRUD operations on Employee entities.

## Overview

This project implements a RESTful API for managing employee records, showcasing:

- **Spring Boot 3.2** - Modern Java web application framework
- **Spring Data JPA** - Simplified data access with JPA repositories
- **Hibernate ORM** - Object-Relational Mapping for database operations
- **MySQL Database** - Production database with H2 option for development
- **Custom Exception Handling** - Proper error responses for API consumers
- **Bean Validation** - Input validation using Jakarta Validation

## Project Structure

```
Project_SpringBootJPAEmployeeCrud/
├── pom.xml                                    # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/com/example/employeecrud/
│   │   │   ├── EmployeeCrudApplication.java   # Main Spring Boot class
│   │   │   ├── controller/
│   │   │   │   └── EmployeeController.java    # REST API endpoints
│   │   │   ├── model/
│   │   │   │   └── Employee.java              # JPA Entity
│   │   │   ├── repository/
│   │   │   │   └── EmployeeRepository.java    # JPA Repository
│   │   │   ├── service/
│   │   │   │   ├── EmployeeService.java       # Service interface
│   │   │   │   └── EmployeeServiceImpl.java   # Service implementation
│   │   │   └── exception/
│   │   │       ├── ResourceNotFoundException.java
│   │   │       ├── DuplicateEmailException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       ├── application.properties         # MySQL configuration
│   │       ├── application-h2.properties      # H2 configuration
│   │       └── data.sql                       # Sample data (optional)
│   └── test/
│       └── java/com/example/employeecrud/
│           ├── EmployeeCrudApplicationTests.java
│           └── EmployeeServiceTests.java
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## Prerequisites

- **Java 17** or higher
- **Maven 3.8+**
- **MySQL 8.0+** (or use H2 profile for development)

## Quick Start

### Option 1: Using MySQL (Production)

1. **Create MySQL Database** (or use auto-create):
   ```sql
   CREATE DATABASE training_db;
   ```

2. **Configure Database Connection** in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/training_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

### Option 2: Using H2 (Development/Testing)

Run with H2 profile (no MySQL needed):
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Access H2 Console at: http://localhost:8080/h2-console

## API Endpoints

### Basic CRUD Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create new employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

### Search Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/employees/search?name={name}` | Search by name |
| GET | `/api/employees/department/{dept}` | Get by department |
| GET | `/api/employees/email/{email}` | Get by email |
| GET | `/api/employees/salary?min={min}&max={max}` | Get by salary range |
| GET | `/api/employees/departments` | Get all departments |
| GET | `/api/employees/count/{department}` | Count by department |
| GET | `/api/employees/check-email?email={email}` | Check email availability |

## Key Concepts from Course

### ORM (Object-Relational Mapping)

> "ORM is object relation mapping which is a programming technique for converting the data between relational databases in object oriented programming languages."

### JPA Repository Benefits

> "The beauty of JPA you might have seen in the repository that you do not need to write down any CRUD operations or query. The queries are handled implicitly with the help of the ORM and the JPA persistence API integration."

### Hibernate DDL Auto

> "hibernate DDL auto I have just taken create because for the first time I wanted to create a schema into the database once your first execution is done successfully I will suggest you to keep it changed to the update otherwise it will add every time it will create a new database for you"

## Testing

Run all tests:
```bash
mvn test
```

Tests use H2 in-memory database automatically.

## Sample API Calls

### Create Employee
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 75000
  }'
```

### Get All Employees
```bash
curl http://localhost:8080/api/employees
```

### Get Employee by ID
```bash
curl http://localhost:8080/api/employees/1
```

### Update Employee
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 80000
  }'
```

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

## Course Reference

This project is based on the **Coursera - Java Fullstack Developer Specialization** course, specifically:
- Module: RESTful Web Services and Spring Boot Security
- Topics: Communicate with Database using Hibernate, JPA and Hibernate

## License

Educational project - Free to use for learning purposes.
