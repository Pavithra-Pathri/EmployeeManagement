# Employee Management System (Spring Boot & Security Assignment)

This repository contains my implementation of the Spring Boot Employee Management System with JWT authentication. 

It provides CRUD APIs for managing employee records (including pagination and sorting) and secures them using stateless JWT authentication.

## Tech Stack Used
- **Backend:** Spring Boot (v3.2.0), Spring Data JPA, Hibernate, Spring Security
- **Database:** MySQL
- **Java Version:** JDK 21
- **Build Tool:** Maven

---

## Setup & Running the Application

### 1. Database Setup
Make sure your local MySQL server is running, and create a new database:
```sql
CREATE DATABASE employee_db;
```
The tables (`users` and `employees`) will be created automatically by Hibernate when the application starts.

### 2. Configuration
Open `src/main/resources/application.properties` and update your MySQL username and password if they are different from the defaults:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```
*(Alternatively, you can set the environment variables `DB_USERNAME` and `DB_PASSWORD` in your system or IDE run configurations).*

### 3. Running the App
- **From IDE (IntelliJ):** Run the `EmployeeManagementApplication.java` main class.
- **From Terminal (Maven):**
  ```bash
  mvn clean install
  mvn spring-boot:run
  ```
The application will start on port `8080` (`http://localhost:8080`).

---

## API Endpoints

### 1. Authentication (Public)
* **Register a User:** `POST /api/auth/register`
  * Body:
    ```json
    {
      "username": "testuser",
      "email": "testuser@example.com",
      "password": "Password@123",
      "role": "ROLE_USER"
    }
    ```
    *(Note: Password must be at least 8 characters and include uppercase, lowercase, numbers, and a special character).*
* **Login User:** `POST /api/auth/login`
  * Body:
    ```json
    {
      "username": "testuser",
      "password": "Password@123"
    }
    ```
  * Response returns a JWT token.

### 2. Employees (Requires Authentication)
All employee endpoints require you to pass the JWT token in the header as:
`Authorization: Bearer <your_jwt_token>`

* **Create Employee:** `POST /api/employees`
  * Body:
    ```json
    {
      "name": "Alice Johnson",
      "email": "alice@example.com",
      "department": "Engineering",
      "position": "Senior Developer",
      "salary": 95000.00,
      "dateOfJoining": "2023-06-01"
    }
    ```
* **Get All Employees:** `GET /api/employees`
  * Supports pagination and sorting query parameters:
    * `pageNo` (default: 0)
    * `pageSize` (default: 10)
    * `sortBy` (default: id)
    * `sortDir` (default: asc)
* **Get Employee by ID:** `GET /api/employees/{id}`
* **Update Employee:** `PUT /api/employees/{id}`
* **Delete Employee:** `DELETE /api/employees/{id}`

### 3. Users (Requires Authentication)
* **Get All Registered Users:** `GET /api/users`
  * Returns a list of users (showing `id`, `username`, `email`, `role`) with sensitive password hashes excluded.

---

## Running the Unit Tests
I have implemented unit and integration tests using JUnit 5 and Mockito. You can run all the tests by executing:
```bash
mvn test
```
The tests use an in-memory H2 database (configured in `src/test/resources/application-test.properties`), so no active MySQL connection is needed during testing.
