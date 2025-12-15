# Student Management System API

Production-ready Spring Boot REST API for managing students, built with clean layering (controller → service → repository → DTO → exception) and JPA auditing.

## Tech Stack
- Spring Boot 3 (Web, Data JPA, Validation)
- MySQL
- Maven
- Lombok

## Project Structure
- `controller` — REST endpoints (no business logic)
- `service` — application logic and validation
- `repository` — JPA persistence and custom queries
- `dto` — request/response payloads
- `entity` — database models with auditing
- `exception` — typed exceptions and global handler

## Getting Started
1. Prerequisites: JDK 17+, Maven, MySQL running.
2. Configure DB in `src/main/resources/application.properties`:
   - `spring.datasource.url=jdbc:mysql://localhost:3306/student_db`
   - `spring.datasource.username=<your_user>`
   - `spring.datasource.password=<your_password>`
3. Build & run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
4. Base URL: `http://localhost:8080/api/students`

## API Endpoints
- `POST /api/students` — create
- `GET /api/students/{id}` — fetch by id
- `GET /api/students` — paginated list with optional `branch`, `yop`
- `PUT /api/students/{id}` — full update
- `PATCH /api/students/{id}` — partial update (only provided fields)
- `DELETE /api/students/{id}` — soft delete (`active = false`)

### Sample Payloads
Create (POST):
```json
{
  "fullName": "Alex Doe",
  "email": "alex.doe@example.com",
  "phone": "+1-555-0101",
  "branch": "CSE",
  "yop": 2025
}
```

Full update (PUT):
```json
{
  "fullName": "Alexandra Doe",
  "email": "alex.doe@example.com",
  "phone": "+1-555-0102",
  "branch": "CSE",
  "yop": 2026
}
```

Partial update (PATCH):
```json
{
  "phone": "+1-555-0103",
  "branch": "ECE"
}
```

### List with Pagination & Filters
`GET /api/students?page=0&size=10&sort=createdAt,desc&branch=CSE&yop=2025`

### Typical Error Response
```json
{
  "timestamp": "2025-01-01T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "errors": [
    "email: Email must be valid"
  ],
  "path": "/api/students"
}
```

## Notes
- Soft-deleted students are excluded from list/get/update.
- Email is unique; conflicts return HTTP 400 with a clear message.
- Auditing sets `createdAt` and `updatedAt` automatically.

