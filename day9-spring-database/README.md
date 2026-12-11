# Day 9 - Spring Boot with a Database

## Project
Task Manager REST API using Spring Boot, Spring Data JPA and H2 Database.

## Features
- Create, read, update and delete tasks.
- Store tasks using H2 database.
- Retrieve tasks by ID.
- Filter tasks by status.
- Validate task titles.
- Return 400 for invalid task data.
- Return 404 when a task is not found.
- Preserve data after application restart.

## Technologies
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- REST API
- Bean Validation

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get task by ID |
| GET | /api/tasks?status=TODO | Filter by status |
| POST | /api/tasks | Create task |
| PUT | /api/tasks/{id} | Update task |
| DELETE | /api/tasks/{id} | Delete task |

## Database
Uses file-based H2 storage at `./data/tasksdb`.

H2 console: `/h2-console`

## Run
`./mvnw spring-boot:run`

## Testing
Tested CRUD operations, status filtering, invalid input, missing task IDs, and persistence after restarting the application.


## PostgreSQL Configuration

H2 is the default local database. PostgreSQL can be selected using:
- SPRING_DATASOURCE_URL
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD
- SPRING_DATASOURCE_DRIVER_CLASS_NAME=org.postgresql.Driver

The PostgreSQL JDBC driver is included in the Maven dependencies.
