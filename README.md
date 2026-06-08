# Med Case API

Med Case API is a Spring Boot backend project for managing patient records.
The project was built as a learning project to practice backend development with Java, Spring Boot, REST APIs, database persistence, authentication, testing, and API documentation.

## Features

* Patient CRUD operations
* User registration and login
* JWT-based authentication
* Protected API endpoints
* DTOs for request and response handling
* Input validation
* Global exception handling
* SQL Server database connection
* Flyway database migrations
* Custom repository queries
* Swagger/OpenAPI documentation
* Repository tests with JUnit 5, `@DataJpaTest`, and H2

## Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* JWT
* SQL Server
* Flyway
* Swagger/OpenAPI
* JUnit 5
* H2 Database
* Maven

## Project Structure

```text
src/main/java/com/example/mec_case_api
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
└── service
```

## Main Endpoints

### Authentication

```http
POST /auth/register
POST /auth/login
```

### Patients

```http
GET    /api/patients
POST   /api/patients
GET    /api/patients/{id}
PUT    /api/patients/{id}
DELETE /api/patients/{id}
```

### Custom Query Endpoints

```http
GET /api/patients/by-last-name?lastName=Sargsyan
GET /api/patients/ordered-by-last-name?age=20
```

## Example Patient JSON

```json
{
  "firstName": "Anna",
  "lastName": "Sargsyan",
  "age": 25
}
```

## Authentication Flow

First, register a user:

```http
POST /auth/register
```

```json
{
  "username": "doctor",
  "password": "doctor123"
}
```

Then log in:

```http
POST /auth/login
```

```json
{
  "username": "doctor",
  "password": "doctor123"
}
```

The login response returns a JWT token.
Use this token in Postman or Swagger as a Bearer Token when calling protected patient endpoints.

```text
Authorization: Bearer <token>
```

## Database Migrations

The project uses Flyway to manage database schema changes.

Migration files are located in:

```text
src/main/resources/db/migration
```

Current migration:

```text
V1__create_users_and_patients_tables.sql
```

Hibernate is set to validate the schema instead of creating tables automatically:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

## Environment Variables

The project uses environment variables for sensitive data.

Before running the project, set these variables:

```text
DB_USERNAME
DB_PASSWORD
JWT_SECRET
JWT_EXPIRATION
```

Example:

```text
DB_USERNAME=med_case_login
DB_PASSWORD=your_database_password
JWT_SECRET=your_long_jwt_secret_key
JWT_EXPIRATION=3600000
```

## Running the Project

1. Clone the repository.
2. Create a SQL Server database named:

```text
med_case_db
```

3. Set the required environment variables.
4. Run the application from IntelliJ or with Maven.
5. Open Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## Testing

Repository tests are written with JUnit 5 and `@DataJpaTest`.

The tests use H2 as an in-memory database, so they do not depend on the local SQL Server database.

To run tests:

```bash
mvn test
```

## What I Practiced

While building this project, I practiced:

* Building REST APIs with Spring Boot
* Using layered architecture
* Working with DTOs
* Connecting Spring Boot to SQL Server
* Using Spring Data JPA repositories
* Writing custom repository queries
* Handling validation and exceptions
* Adding JWT authentication with Spring Security
* Managing database schema with Flyway
* Writing repository tests with JUnit
* Documenting APIs with Swagger

## Planned Improvements

* Add more service-layer tests
* Add controller integration tests
* Add Docker support
* Add refresh tokens
* Add role-based access rules for admin and doctor users
* Add a medical case entity connected to patients
