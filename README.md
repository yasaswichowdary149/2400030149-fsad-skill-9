# Student API (Spring Boot)

A simple Spring Boot application demonstrating global exception handling with `@ControllerAdvice` and custom exceptions.

## Key Features
- `@ControllerAdvice`-based global exception handling
- Custom exceptions:
  - `StudentNotFoundException` (404)
  - `InvalidInputException` (400)
- Structured JSON error response with `timestamp`, `statusCode`, `message`, and `path`

## Run (requires Maven)

1. Install Maven (https://maven.apache.org/install.html)
2. Run the application:

```bash
mvn spring-boot:run
```

## Endpoint

### GET /student/{id}

- Returns student details for a valid numeric `id`
- Returns a structured error response for invalid IDs or missing students

#### Examples

- Valid: `GET http://localhost:8080/student/1`
- Not found: `GET http://localhost:8080/student/999`
- Invalid format: `GET http://localhost:8080/student/foo`

## Error Response Format

```json
{
  "timestamp": "2026-03-16T...Z",
  "statusCode": 400,
  "message": "Student ID must be a number",
  "path": "/student/foo"
}
```

## GitHub Push

To push this project to GitHub:

```bash
git init
git add .
git commit -m "Add global exception handling with custom exceptions"
# Replace <your-repo-url> with your GitHub repo URL
git remote add origin <your-repo-url>
git push -u origin main
```
