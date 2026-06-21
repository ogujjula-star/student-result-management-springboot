# Student Result Management System

A full-stack **Spring Boot REST application** to manage student academic records. An administrator can add, update and delete student marks &amp; CGPA, while students can look up their result by entering their roll number. Built with **Spring Data JPA / Hibernate** over **MySQL**, following a clean **Controller → Service → Repository** layered architecture.

> Personal project demonstrating REST API development, ORM-based persistence, validation, and global exception handling with Spring Boot.

---

## ✨ Features

- **Admin login** to access the marks-management panel.
- **Add / update / delete** student records (roll number, name, marks, CGPA).
- **Student result lookup** by roll number.
- **RESTful APIs** with proper HTTP status codes (`200`, `201`, `400`, `401`, `404`).
- **Bean Validation** on incoming requests (`@Valid`, `@NotNull`, `@NotBlank`).
- **Global exception handling** returning consistent JSON error responses.
- **Lightweight Bootstrap UI** (served from `/`) that consumes the REST API.
- Database schema auto-created by Hibernate; sample data seeded on first run.

---

## 🛠 Tech Stack

| Layer        | Technology |
|--------------|------------|
| Language     | Java 8 |
| Framework    | Spring Boot 2.7, Spring Web, Spring Data JPA |
| ORM          | Hibernate (JPA) |
| Database     | MySQL |
| Build / Deps | Maven |
| Frontend     | HTML, Bootstrap 4, Vanilla JS (Fetch API) |
| Testing      | JUnit 5, H2 (in-memory, test scope) |

---

## 🏗 Architecture

```
com.sridhar.srms
├── entity        # JPA entities (Student, Admin)
├── repository    # Spring Data JPA repositories
├── service       # Business logic (interfaces + implementations)
├── controller    # REST controllers (/api/students, /api/admin)
├── dto           # Request/response payloads with validation
└── exception     # ResourceNotFoundException + GlobalExceptionHandler
```

---

## 🚀 Getting Started

### Prerequisites
- JDK 8 or higher
- Maven 3.6+
- MySQL 8 running locally

### 1. Clone
```bash
git clone https://github.com/<your-username>/student-result-management-system.git
cd student-result-management-system
```

### 2. Configure the database
Update `src/main/resources/application.properties` with your MySQL credentials if they differ:
```properties
spring.datasource.username=root
spring.datasource.password=root
```
The database (`student_result_db`) and tables are created automatically on first run — no manual SQL needed.

### 3. Run
```bash
mvn spring-boot:run
```
The app starts on **http://localhost:8080**.

- Open `http://localhost:8080/` for the web UI.
- Default admin credentials: **admin / admin123**
- Sample roll numbers to try: **101, 102, 103**

---

## 📡 REST API Reference

Base URL: `http://localhost:8080/api`

| Method | Endpoint                      | Description                       | Body |
|--------|-------------------------------|-----------------------------------|------|
| POST   | `/admin/login`                | Validate admin credentials        | `{ "username": "...", "password": "..." }` |
| POST   | `/students`                   | Add a student                     | `{ "rollNo": 104, "name": "...", "marks": 410, "cgpa": 8.1 }` |
| GET    | `/students`                   | List all students                 | – |
| GET    | `/students/{rollNo}`          | Get a student's result by roll no | – |
| PUT    | `/students/{rollNo}/marks`    | Update marks &amp; CGPA           | `{ "marks": 450, "cgpa": 8.9 }` |
| DELETE | `/students/{rollNo}`          | Delete a student                  | – |

### Sample requests

```bash
# Admin login
curl -X POST http://localhost:8080/api/admin/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Add a student
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"rollNo":104,"name":"Isha Rao","marks":430,"cgpa":8.4}'

# Look up a result
curl http://localhost:8080/api/students/101

# Update marks & CGPA
curl -X PUT http://localhost:8080/api/students/101/marks \
  -H "Content-Type: application/json" \
  -d '{"marks":490,"cgpa":9.4}'
```

---

## 🧪 Tests

```bash
mvn test
```
Tests run against an in-memory **H2** database, so MySQL is not required to build the project.

---

## 👤 Author

**Veeramreddy Sridhar Reddy**
Java Developer — Spring Boot · Microservices · REST APIs
Hyderabad, India

---

## 📄 License

Released under the [MIT License](LICENSE).
