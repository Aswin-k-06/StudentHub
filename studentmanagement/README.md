# Student Management System

A RESTful backend application built using Java and Spring Boot to manage students and departments. The project demonstrates REST API development, relational database management, validation, exception handling, testing, and API documentation.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- MySQL
- Maven
- JUnit 5 and Mockito
- Swagger / OpenAPI
- Spring Boot Actuator
- SLF4J / Logback

## Features

- Create, retrieve, update and delete student records.
- Manage departments.
- Establish Many-to-One and One-to-Many relationships between students and departments.
- Assign students to departments.
- Search students using different criteria.
- Pagination and sorting.
- Input validation using Jakarta Validation.
- Centralized exception handling.
- DTO-based request and response handling.
- Database operations using Spring Data JPA and JPQL.
- Transaction management.
- Unit testing using JUnit 5 and Mockito.
- Interactive API documentation using Swagger UI.
- Application logging and monitoring using Spring Boot Actuator.

## Project Structure

```text
src/main/java/com/example/studentmanagement/
├── HelloController.java
├── DepartmentController.java
├── StudentService.java
├── DepartmentService.java
├── StudentRepository.java
├── DepartmentRepository.java
├── Student.java
├── Department.java
├── StudentDTO.java
├── StudentResponseDTO.java
├── DepartmentResponseDTO.java
└── GlobalExceptionHandler.java
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE student_management;
```

Configure your database connection in `application.properties`. Use environment variables for credentials rather than committing passwords.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/Aswin-k-06/student-management-system.git
```

Navigate to the project directory:

```bash
cd studentmanagement
```

Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI specification:

`http://localhost:8080/v3/api-docs`

## Monitoring

Application health:

`http://localhost:8080/actuator/health`

Application information:

`http://localhost:8080/actuator/info`

Available metrics:

`http://localhost:8080/actuator/metrics`

## Running Tests

Execute the test suite:

```powershell
.\mvnw.cmd clean test
```

Unit tests use JUnit 5 and Mockito to test service-layer behaviour.

## Future Improvements

- Spring Security and JWT authentication.
- Role-based authorization.
- Integration testing.
- Docker-based deployment.
- Cloud deployment.

## Author

**Aswin Krishna**

GitHub: https://github.com/Aswin-k-06

## Screenshots

### Swagger API Documentation
![Swagger UI](screenshots/swagger-ui.png)

### Student API Response
![Student API](screenshots/student-api.png)

### Application Health
![Actuator Health](screenshots/actuator-health.png)