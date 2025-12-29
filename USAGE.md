# Usage Guide - Spring Boot JPA Employee CRUD

This guide provides detailed usage examples for all API endpoints.

## Table of Contents

1. [Setup and Running](#setup-and-running)
2. [Employee CRUD Operations](#employee-crud-operations)
3. [Search and Filter Operations](#search-and-filter-operations)
4. [Error Handling](#error-handling)
5. [Postman Collection](#postman-collection)

---

## Setup and Running

### Using MySQL

1. **Install MySQL** and ensure it's running on port 3306

2. **Update `application.properties`**:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/training_db?createDatabaseIfNotExist=true
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build and Run**:
   ```bash
   # Build the project
   mvn clean package

   # Run the application
   mvn spring-boot:run

   # Or run the JAR directly
   java -jar target/employee-crud-1.0.0.jar
   ```

### Using H2 (No MySQL Required)

```bash
# Run with H2 profile
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Access H2 Console:
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

---

## Employee CRUD Operations

### 1. Create Employee (POST)

**Endpoint**: `POST /api/employees`

**Request**:
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 75000.00
  }'
```

**Response** (201 Created):
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "department": "Engineering",
  "salary": 75000.00
}
```

**Validation Errors** (400 Bad Request):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "errors": {
    "firstName": "First name is required",
    "email": "Please provide a valid email address"
  },
  "errorCode": "VALIDATION_FAILED"
}
```

---

### 2. Get All Employees (GET)

**Endpoint**: `GET /api/employees`

**Request**:
```bash
curl http://localhost:8080/api/employees
```

**Response** (200 OK):
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 75000.00
  },
  {
    "id": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "department": "Marketing",
    "salary": 65000.00
  }
]
```

---

### 3. Get Employee by ID (GET)

**Endpoint**: `GET /api/employees/{id}`

**Request**:
```bash
curl http://localhost:8080/api/employees/1
```

**Response** (200 OK):
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "department": "Engineering",
  "salary": 75000.00
}
```

**Not Found** (404):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "message": "Employee not found with id : '999'",
  "details": "uri=/api/employees/999",
  "errorCode": "RESOURCE_NOT_FOUND"
}
```

---

### 4. Update Employee (PUT)

**Endpoint**: `PUT /api/employees/{id}`

**Request**:
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.updated@example.com",
    "department": "Engineering",
    "salary": 85000.00
  }'
```

**Response** (200 OK):
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.updated@example.com",
  "department": "Engineering",
  "salary": 85000.00
}
```

---

### 5. Delete Employee (DELETE)

**Endpoint**: `DELETE /api/employees/{id}`

**Request**:
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

**Response** (200 OK):
```json
{
  "message": "Employee deleted successfully",
  "id": "1"
}
```

---

## Search and Filter Operations

### Search by Name

**Endpoint**: `GET /api/employees/search?name={name}`

```bash
curl "http://localhost:8080/api/employees/search?name=John"
```

Searches both first name and last name (case-insensitive).

---

### Get by Department

**Endpoint**: `GET /api/employees/department/{department}`

```bash
curl http://localhost:8080/api/employees/department/Engineering
```

---

### Get by Email

**Endpoint**: `GET /api/employees/email/{email}`

```bash
curl http://localhost:8080/api/employees/email/john.doe@example.com
```

---

### Get by Salary Range

**Endpoint**: `GET /api/employees/salary?min={min}&max={max}`

```bash
curl "http://localhost:8080/api/employees/salary?min=50000&max=80000"
```

---

### Get All Departments

**Endpoint**: `GET /api/employees/departments`

```bash
curl http://localhost:8080/api/employees/departments
```

**Response**:
```json
["Engineering", "Marketing", "HR", "Finance"]
```

---

### Count Employees by Department

**Endpoint**: `GET /api/employees/count/{department}`

```bash
curl http://localhost:8080/api/employees/count/Engineering
```

**Response**:
```json
{
  "department": "Engineering",
  "employeeCount": 5
}
```

---

### Check Email Availability

**Endpoint**: `GET /api/employees/check-email?email={email}`

```bash
curl "http://localhost:8080/api/employees/check-email?email=new.user@example.com"
```

**Response**:
```json
{
  "email": "new.user@example.com",
  "available": true
}
```

---

## Error Handling

### Resource Not Found (404)

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "message": "Employee not found with id : '999'",
  "details": "uri=/api/employees/999",
  "errorCode": "RESOURCE_NOT_FOUND"
}
```

### Duplicate Email (409 Conflict)

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "message": "An employee with email 'john.doe@example.com' already exists",
  "details": "uri=/api/employees",
  "errorCode": "DUPLICATE_EMAIL"
}
```

### Validation Error (400 Bad Request)

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "errors": {
    "firstName": "First name must be between 2 and 50 characters",
    "email": "Please provide a valid email address"
  },
  "errorCode": "VALIDATION_FAILED"
}
```

---

## Postman Collection

Import this JSON into Postman to get a pre-configured collection:

```json
{
  "info": {
    "name": "Employee CRUD API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Create Employee",
      "request": {
        "method": "POST",
        "url": "http://localhost:8080/api/employees",
        "header": [{"key": "Content-Type", "value": "application/json"}],
        "body": {
          "mode": "raw",
          "raw": "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@example.com\",\"department\":\"Engineering\",\"salary\":75000}"
        }
      }
    },
    {
      "name": "Get All Employees",
      "request": {
        "method": "GET",
        "url": "http://localhost:8080/api/employees"
      }
    },
    {
      "name": "Get Employee by ID",
      "request": {
        "method": "GET",
        "url": "http://localhost:8080/api/employees/1"
      }
    },
    {
      "name": "Update Employee",
      "request": {
        "method": "PUT",
        "url": "http://localhost:8080/api/employees/1",
        "header": [{"key": "Content-Type", "value": "application/json"}],
        "body": {
          "mode": "raw",
          "raw": "{\"firstName\":\"John\",\"lastName\":\"Updated\",\"email\":\"john@example.com\",\"department\":\"Engineering\",\"salary\":80000}"
        }
      }
    },
    {
      "name": "Delete Employee",
      "request": {
        "method": "DELETE",
        "url": "http://localhost:8080/api/employees/1"
      }
    }
  ]
}
```

---

## Tips

1. **First Run**: Use `spring.jpa.hibernate.ddl-auto=create` to create the schema
2. **Subsequent Runs**: Change to `update` to preserve data
3. **Development**: Use H2 profile for quick testing without MySQL
4. **Production**: Always use MySQL with proper credentials
5. **Logging**: Enable SQL logging in properties to debug queries
