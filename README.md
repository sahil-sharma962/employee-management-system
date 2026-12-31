# Employee Management System
Live frontend: https://employee-frontend-lilac.vercel.app
Live API: https://employee-management-system-c1vl.onrender.com/api/employees
A RESTful backend application to manage employee records. Built with **Java 21, Spring Boot, Spring Data JPA and MySQL**, using a layered architecture (Controller > Service > Repository > Entity).

## Features

- Add, view, update and delete employees (full CRUD)
- Request validation (name required, valid email required)
- Duplicate email check (on add and on update)
- Custom exceptions with a global exception handler
- Proper HTTP status codes: `201`, `400`, `404`, `409`
- Database password kept out of the code (read from an environment variable)

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot (Spring Web MVC) |
| Database access | Spring Data JPA, Hibernate |
| Database | MySQL |
| Validation | Jakarta Bean Validation |
| Build tool | Maven |
| API testing | Postman |

## Project Structure

```
src/main/java/com/sahil/employee_management_system
├── EmployeeManagementSystemApplication.java
├── controller
│   ├── EmployeeController.java        (REST endpoints)
│   ├── GlobalExceptionHandler.java    (error responses)
│   └── HelloController.java           (health check)
├── service
│   ├── EmployeeService.java           (business logic)
│   ├── EmployeeNotFoundException.java
│   └── DuplicateEmailException.java
├── repository
│   └── EmployeeRepository.java        (database access)
└── entity
    └── Employee.java                  (maps to the employees table)
```

## How to Run

**Requirements:** Java 21, Maven (or the included `mvnw`), MySQL.

1. Clone the repository.
2. Create the database in MySQL:
   ```sql
   CREATE DATABASE employeedb;
   ```
3. Check the username and URL in `src/main/resources/application.properties` (default: `root`, `localhost:3306`).
4. Set your MySQL password in the `DB_PASSWORD` environment variable.
    - **IntelliJ IDEA:** Run > Edit Configurations > select the application > Environment variables > `DB_PASSWORD=your_password`
    - **Windows (terminal):** `setx DB_PASSWORD "your_password"` and restart the terminal
5. Run `EmployeeManagementSystemApplication`. The server starts on `http://localhost:8080`.

The `employees` table is created automatically by Hibernate.

## API Endpoints

Base URL: `http://localhost:8080/api/employees`

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | `/api/employees` | Add a new employee | 201 Created |
| GET | `/api/employees` | Get all employees | 200 OK |
| GET | `/api/employees/{id}` | Get an employee by id | 200 OK |
| PUT | `/api/employees/{id}` | Update an employee | 200 OK |
| DELETE | `/api/employees/{id}` | Delete an employee | 200 OK |

### Sample request (POST /api/employees)

```json
{
  "name": "Rahul Verma",
  "email": "rahul@example.com",
  "phone": "9999999999",
  "department": "IT",
  "designation": "Java Developer",
  "salary": 40000,
  "joiningDate": "2026-12-20"
}
```

### Sample response (201 Created)

```json
{
  "id": 1,
  "name": "Rahul Verma",
  "email": "rahul@example.com",
  "phone": "9999999999",
  "department": "IT",
  "designation": "Java Developer",
  "salary": 40000.0,
  "joiningDate": "2026-12-20"
}
```

## Error Responses

| Situation | Status | Response |
|---|---|---|
| Employee id does not exist | 404 Not Found | `Employee not found with id 99` |
| Email already used by another employee | 409 Conflict | `Email already exists` |
| Name or email missing/invalid | 400 Bad Request | `{"name": "Name Is Required", "email": "Enter a valid email"}` |

## What I Learned

- Building a layered REST API with Spring Boot
- Mapping Java classes to MySQL tables using JPA and Hibernate
- Constructor-based dependency injection
- Validation and centralized exception handling with `@RestControllerAdvice`
- Keeping secrets out of source code using environment variables

## Possible Improvements

- Use DTOs instead of exposing the entity directly
- Pagination and search by department
- API documentation with Swagger/OpenAPI
- Unit and integration tests

## Author

Sahil Sharma
