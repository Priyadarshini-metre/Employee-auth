# Employee Auth Hub

A secure Employee Management System built using **Spring Boot**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**. This application allows users to register, log in, and perform CRUD operations on employee records with secure authentication.

## Features

### Authentication
- User Registration
- User Login
- Password Encryption using BCrypt
- JWT Token Generation
- Secure Authentication using Spring Security

### Employee Management
- Add Employee
- View All Employees
- View Employee by ID
- Update Employee
- Delete Employee
- Pagination (In Progress)
- Sorting (In Progress)

## Technology Stack

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- MySQL
- JWT (JSON Web Token)
- Maven
- Lombok
- VS Code

## Project Structure

```
employee-auth-hub
│
├── src
│   ├── main
│   │
│   ├── java
│   │   └── com.example.employeeauthhub
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       └── EmployeeAuthHubApplication.java
│   │
│   └── resources
│       └── application.properties
│
├── pom.xml
└── README.md
```

## Database

Database Name

```
employee_db
```

Tables

- users
- employees

## API Endpoints

### Authentication APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /auth/register | Register a new user |
| POST | /auth/login | Login and receive JWT Token |

### Employee APIs

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /employees | Add Employee |
| GET | /employees | Get All Employees |
| GET | /employees/{id} | Get Employee by ID |
| PUT | /employees/{id} | Update Employee |
| DELETE | /employees/{id} | Delete Employee |

## Sample Registration Request

```json
{
  "username": "priya",
  "email": "priya@gmail.com",
  "password": "12345",
  "role": "USER"
}
```

## Sample Login Request

```json
{
  "username": "priya",
  "password": "12345"
}
```

## Sample Employee Request

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "department": "IT",
  "position": "Java Developer",
  "salary": 70000,
  "dateOfJoining": "2026-07-13"
}
```

## Setup Instructions

### Clone Repository

```bash
git clone https://github.com/your-username/employee-auth-hub.git
```

### Navigate to Project

```bash
cd employee-auth-hub
```

### Configure MySQL

Create a database named

```
employee_db
```

Update the following properties in `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Run the Project

```bash
mvn spring-boot:run
```

Application will start on

```
http://localhost:8080
```

## Future Enhancements

- JWT Authentication Filter
- Role-Based Authorization
- Pagination
- Sorting
- Validation
- Global Exception Handling
- Swagger API Documentation
- Unit Testing
- React Frontend

## Author

**Priyadarshini Nagashetty Metre**

- GitHub: https://github.com/Priyadarshini-metre
- LinkedIn: https://www.linkedin.com/in/priyadarshini-metre-1b354b2a7/

---

⭐ If you found this project useful, consider giving it a star on GitHub!
