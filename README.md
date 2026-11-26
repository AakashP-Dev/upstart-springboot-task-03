# upstart-springboot-task03
```markdown
# Task 03 — JPA Persistence

## Overview
This repository contains a Spring Boot REST API developed for **Task 03** of the Spring Boot Development Internship at UpStartInterns.

The application persists employee and department records into a **PostgreSQL** database using **Spring Data JPA**, establishing a mapped **Many-to-One** relationship between `Employee` and `Department` entities with automatic schema management.

---

## What Was Implemented & Design Decisions

- **Two Entities with Mapped Relationship (`@ManyToOne`):** Created `Department` (`deptId`, `deptName`) and `Employee` (`empId`, `empName`, `role`, `department`) entity classes. Used `@ManyToOne` with `@JoinColumn` on `Employee` to link multiple employees to a single department via a foreign key while avoiding bidirectional JSON recursion.
- **Preventing Duplicate Department Records:** Added a custom query method (`findByDeptName`) in `DepartmentRepository` so `EmployeeService` checks PostgreSQL for an existing department before creating a new one, ensuring employees in the same department share the same `deptId`.
- **Repository Interfaces (`JpaRepository`):** Implemented `DepartmentRepository` and `EmployeeRepository` extending `JpaRepository` to handle CRUD operations without boilerplate SQL.
- **Schema Management via DDL Config:** Configured `spring.jpa.hibernate.ddl-auto=update` in `application.properties` so Hibernate automatically generates and updates the PostgreSQL tables and foreign key constraints on startup.
- **Validation & JSON Error Handling:** Used Bean Validation (`@Valid`, `@NotBlank`) on incoming request DTOs alongside a `@RestControllerAdvice` exception handler to return clean `400 Bad Request` JSON error responses.

---

## API Documentation

### Available Endpoints

| HTTP Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/employees` | Validates input, reuses or creates the `Department`, and persists a new `Employee`. |
| `GET` | `/employees` | Retrieves all stored employees along with their mapped department details. |

### Sample Request (`POST /employees`)
```json
{
  "empName": "Aakash",
  "role": "Backend Developer",
  "deptName": "Engineering"
}

```

### Sample Response (`200 OK`)

```json
{
  "empId": 1,
  "empName": "Aakash",
  "role": "Backend Developer",
  "deptName": "Engineering"
}

```

---

## Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 4.x (Spring Web, Spring Data JPA, Spring Validation)
* **Database:** PostgreSQL
* **Build Tool:** Maven

---

## Prerequisites & Setup

1. Ensure **Java 17+** and **PostgreSQL** are installed and running locally.
2. Create an empty PostgreSQL database in pgAdmin or `psql`:
```sql
CREATE DATABASE upstart_task03;

```


3. Update `src/main/resources/application.properties` with your local PostgreSQL credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/upstart_task03
spring.datasource.username=postgres
spring.datasource.password=YOUR_POSTGRES_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

```



---

## How to Run

1. Clone this repository:
```bash
git clone [https://github.com/AakashP-Dev/springboot-task03.git](https://github.com/AakashP-Dev/springboot-task03.git)

```


2. Navigate into the project directory:
```bash
cd springboot-task03

```


3. Run the application with a single command:
* **Windows (Command Prompt / PowerShell):**
```cmd
.\mvnw.cmd spring-boot:run

```


* **Linux / macOS / Git Bash:**
```bash
./mvnw spring-boot:run

```




4. Test the endpoints in Postman at `http://localhost:8080/employees`.

```

```
