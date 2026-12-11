# Day 8 - Spring Boot Task Manager API

## Overview
A REST API built using Java and Spring Boot.

## Technologies
- Java
- Spring Boot
- Maven
- REST API
- JSON

## Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/tasks/hello | Hello API response |\n| GET | /api/tasks/hello | Hello API response |\n| GET | /api/tasks/hello | Hello API response |\n| GET | /api/tasks | Get all tasks |
| GET | /api/tasks/{id} | Get task by ID |
| POST | /api/tasks | Create a task |
| PUT | /api/tasks/{id} | Update a task |
| DELETE | /api/tasks/{id} | Delete a task |

## Run the application

./mvnw spring-boot:run

Base URL: http://localhost:8080

Data is stored in an in-memory list and resets when the application restarts.


## HTTP Response Handling

- GET returns 200 when the requested task exists.
- POST returns 201 Created after adding a task.
- PUT returns 200 when an existing task is updated.
- DELETE returns 204 No Content after successful deletion.
- Requests for missing task IDs return 404 Not Found.

The task list is stored in memory and resets when the application restarts.
