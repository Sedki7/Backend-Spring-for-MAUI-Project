# Project & Task Manager API: Spring Boot ☕

REST API for the [.NET MAUI project manager app](https://github.com/Sedki7/MauiProject). It stores users, projects and tasks in PostgreSQL and exposes them over JSON.

## Endpoints

| Resource | Base path | Operations |
| --- | --- | --- |
| Users | `/api/users` | create, get one / all, delete, get a user's projects |
| Projects | `/api/projects` | create, get one / all, delete, add contributors |
| Tasks | `/api/tasks` | create, get one / all, delete |

OpenAPI docs are served at `/api-docs` (springdoc).

## Tech stack

Java 21 · Spring Boot 3.5 · Spring Web · Spring Data JPA (Hibernate) · PostgreSQL · springdoc-openapi · Maven

## Project structure

```
backend-spring/src/main/java/com/example/spring_boot/
├── controllers/    # UserController, ProjectController, TaskController
├── services/       # Business logic
├── repositories/   # Spring Data JPA repositories
├── models/         # User, Project, Task entities
└── request_dtos/   # CreateProject, CreateTask
```

## Run locally

Set your database connection through environment variables rather than in `application.properties`:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/tasks
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=your-password
cd backend-spring
./mvnw spring-boot:run
```

The API starts on http://localhost:8080.
