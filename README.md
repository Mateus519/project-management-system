# Project Management Assessment
**Java 17 · Spring Boot 3 · Hexagonal Architecture · JWT · Docker · MySQL**

## Overview
This repository contains a Project & Task Management system developed as a technical assessment.
The solution is built following **Clean / Hexagonal Architecture (Ports & Adapters)** principles,
ensuring separation of concerns, testability, and scalability.

The application enforces business rules, authentication with JWT, authorization by ownership,
and runs in a fully containerized environment using Docker.

---

## Architecture
The system follows **Hexagonal Architecture**:

```
domain/
application/
infrastructure/
presentation/
```

- **Domain**: Core entities and business rules (framework-agnostic)
- **Application**: Use cases and ports
- **Infrastructure**: Persistence (JPA), security (JWT), external adapters
- **Presentation**: REST controllers and web interface

---

## Run the Project (One Command)
### Requirements
- Docker
- Docker Compose

### Start
From the project root:

```bash
docker compose up --build
```

This command will:
- Build the Spring Boot application
- Start MySQL
- Initialize the database
- Expose the API and frontend

No additional configuration is required.

---

## Test Credentials
No default users are preloaded.

The evaluator can register a new user using the following endpoint:

```
POST /api/auth/register
```

Example request body:
```json
{
  "email": "test@example.com",
  "password": "password123"
}
```

The same credentials can then be used to authenticate via:

```
POST /api/auth/login
```

---

## Access URLs
- **Swagger UI**  
  http://localhost:8080/swagger-ui/index.html

- **Web Interface (Dashboard UI)**  
  http://localhost:8080/

---

## Authentication Flow
1. Register a user
2. Login to obtain a JWT
3. Use the token in Swagger via **Authorize**:
   ```
   Bearer <your_token>
   ```

All protected endpoints require a valid JWT.

---

## Main API Endpoints
### Projects
- `POST /api/projects`
- `GET /api/projects`
- `PATCH /api/projects/{id}/activate`

### Tasks
- `POST /api/projects/{projectId}/tasks`
- `PATCH /api/tasks/{id}/complete`

---

## Business Rules
- A project can only be activated if it has **at least one active task**
- Only the **project owner** can modify projects or tasks
- Completed tasks cannot be modified again
- All deletions are **logical (soft delete)**
- Project activation and task completion generate:
  - Audit logs
  - Notifications

---

## Testing
- Unit tests implemented using **JUnit 5** and **Mockito**
- Tests are written at the **application layer**
- No Spring context is loaded (pure unit testing)

---

## Docker Setup
- Multi-stage Docker build
- MySQL 8.0
- Stateless JWT-based security
- Environment fully managed by Docker Compose

---

## Technical Decisions
- **Hexagonal Architecture** was chosen to isolate business logic from frameworks and infrastructure.
- **JWT-based authentication** enables stateless and scalable security.
- **Docker Compose** ensures consistent execution across environments.
- **Spring Boot 3 with Java 17** provides modern language features and long-term support.

---

## Frontend
The project includes a lightweight **dashboard-style web interface** designed to validate
authentication, authorization, and core business workflows.

The frontend allows users to:
- Authenticate using JWT
- Manage projects and tasks
- Visualize project status and task completion

No build tools or external dependencies are required.

---

## Author
**Mateo González**  
Backend Developer.