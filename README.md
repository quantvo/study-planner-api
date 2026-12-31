# Study Planner API

A REST API built with Java and Spring Boot for managing study notes and coursework tasks. Built as a backend- and security-focused portfolio project with clean layered architecture, input validation, and centralized error handling.

## Tech Stack

- **Java 17**
- **Spring Boot 4.2.1**
- **Spring Web & Spring Data JPA**
- **Hibernate ORM**
- **Bean Validation** (`spring-boot-starter-validation`)
- **H2 Database** (in-memory, `jdbc:h2:mem:studyplanner`)
- **Gradle**

## Architecture

The project follows a layered architecture with constructor injection:

`Controller → Service → Repository → Database`

- **Controllers:** `NoteController`, `TaskController` — handle HTTP requests, query parameters, and `@Valid` input triggers.
- **Services:** `NoteService`, `TaskService` — contain business logic (defaulting task status to `TODO`, preventing client-supplied IDs on creation, preserving existing status when omitted on update, ignoring blank filter parameters).
- **Repositories:** `NoteRepository`, `TaskRepository` — Spring Data JPA interfaces with derived query methods for filtering.
- **Entities:** `Note`, `Task`, and `TaskStatus` enum.
- **Error Handling:** `GlobalExceptionHandler` (`@RestControllerAdvice`) — returns structured `400 Bad Request` JSON responses for validation failures and malformed request bodies.

## Getting Started

### Prerequisites

- Java 17+

### Run Locally

```powershell
# Windows (PowerShell)
.\gradlew.bat bootRun
```

The API starts on `http://localhost:8080`. Because it uses an in-memory H2 database, tables are created automatically on startup and data resets when the server stops.

## API Endpoints

### Notes

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/notes` | List all notes |
| `GET` | `/notes/{id}` | Get a note by ID (`404` if not found) |
| `POST` | `/notes` | Create a new note (`201 Created`) |
| `PUT` | `/notes/{id}` | Update an existing note (`200` or `404`) |
| `DELETE` | `/notes/{id}` | Delete a note (`204 No Content` or `404`) |

### Tasks

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/tasks` | List all tasks (supports `?course=` and `?status=` filters) |
| `GET` | `/tasks/{id}` | Get a task by ID (`404` if not found) |
| `POST` | `/tasks` | Create a new task (`201 Created`) |
| `PUT` | `/tasks/{id}` | Update an existing task (`200` or `404`) |
| `DELETE` | `/tasks/{id}` | Delete a task (`204 No Content` or `404`) |

**Query filtering examples:**
- `GET /tasks?course=IN2010`
- `GET /tasks?status=DONE`
- `GET /tasks?course=IN2010&status=TODO`
- `GET /tasks?course=` (blank values are ignored and return all tasks)

## Example Requests (PowerShell)

**Create a task** (`status` defaults to `TODO` when omitted):
```powershell
'{"title":"Read chapter 3","courseCode":"IN2010","dueDate":"2027-01-15"}' | curl.exe -i -X POST http://localhost:8080/tasks -H "Content-Type: application/json" --data-binary "@-"
```

**Update a task** (omitting `status` keeps the existing status):
```powershell
'{"title":"Read chapter 3 (revised)","courseCode":"IN2010","dueDate":"2027-01-18"}' | curl.exe -i -X PUT http://localhost:8080/tasks/1 -H "Content-Type: application/json" --data-binary "@-"
```

**Filter tasks:**
```powershell
curl.exe "http://localhost:8080/tasks?course=IN2010&status=TODO"
```

## Validation & Error Handling

Required fields are validated with `@NotBlank` and `@Valid`. Errors return `400 Bad Request` with JSON bodies instead of stack traces:

- **Missing or blank fields:**
  ```json
  {
    "courseCode": "Course code is required",
    "title": "Title is required"
  }
  ```
- **Invalid JSON, date format, or `TaskStatus` enum value:**
  ```json
  {
    "error": "Invalid JSON, date format, or task status value"
  }
  ```

## Planned Improvements

## Planned Improvements

- **DTOs & input hardening:** Separate request/response DTOs from JPA entities to prevent mass assignment, and add `@Size` limits on text fields.
- **PostgreSQL storage:** Migrate from in-memory H2 to a persistent PostgreSQL database with a dedicated non-superuser role and environment-variable credentials.
- **Automated testing:** Add JUnit and `MockMvc` tests to verify service rules, CRUD endpoints, and validation errors (keeping H2 for tests).
- **Authentication & authorization:** Add Spring Security with user accounts and ownership checks so users can only access their own notes and tasks.
