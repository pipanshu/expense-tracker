# Expense Tracker

A Spring Boot REST API for tracking user expenses. The application supports user registration and expense management with PostgreSQL persistence.

## Features

- Register users
- Create expenses for a user
- List all expenses for a user
- Fetch a single expense by ID
- Update an expense
- Delete an expense
- PostgreSQL database integration with Spring Data JPA
- Basic Spring Security configuration with API routes permitted

## Tech Stack

- Java 17
- Spring Boot 4.0.4
- Spring Web MVC
- Spring Data JPA
- Spring Security
- PostgreSQL
- Lombok
- Maven

## Project Structure

```text
src/main/java/com/pipanshu/expensetracker
|-- config          # Spring Security configuration
|-- controller      # REST controllers
|-- dto             # Request and response DTOs
|-- model           # JPA entities
|-- repository      # Spring Data repositories
`-- service         # Business logic
```

## Prerequisites

- Java 17 or later
- PostgreSQL
- Maven, or use the included Maven wrapper

## Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE expense_tracker;
```

Copy the example configuration:

```powershell
Copy-Item src\main\resources\application.properties.example src\main\resources\application.properties
```

Update `src/main/resources/application.properties` with your PostgreSQL credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD_HERE
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

server.port=8080
```

## Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

The API will be available at:

```text
http://localhost:8080
```

## API Endpoints

### Register User

```http
POST /api/users/register
```

Request body:

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

### Create Expense

```http
POST /api/expenses
```

Request body:

```json
{
  "title": "Lunch",
  "amount": 250.00,
  "date": "2026-07-09",
  "category": "Food",
  "description": "Lunch at cafe",
  "userId": 1
}
```

### Get All Expenses for a User

```http
GET /api/expenses/user/{userId}
```

Example:

```http
GET /api/expenses/user/1
```

### Get Expense by ID

```http
GET /api/expenses/{id}
```

Example:

```http
GET /api/expenses/1
```

### Update Expense

```http
PUT /api/expenses/{id}
```

Request body:

```json
{
  "title": "Dinner",
  "amount": 500.00,
  "date": "2026-07-09",
  "category": "Food",
  "description": "Dinner with friends",
  "userId": 1
}
```

### Delete Expense

```http
DELETE /api/expenses/{id}
```

Returns `204 No Content` when the expense is deleted.

## Example cURL Requests

Register a user:

```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","password":"password123"}'
```

Create an expense:

```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{"title":"Lunch","amount":250.00,"date":"2026-07-09","category":"Food","description":"Lunch at cafe","userId":1}'
```

Get all expenses for a user:

```bash
curl http://localhost:8080/api/expenses/user/1
```

## Testing

Run the test suite:

```powershell
.\mvnw.cmd test
```

On macOS/Linux:

```bash
./mvnw test
```

## Notes

- Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so tables are created or updated automatically from the JPA entities.
- Passwords are currently stored as provided by the API. For production use, add password hashing before saving users.
- The current security configuration permits `/api/users/register` and `/api/expenses/**`.
