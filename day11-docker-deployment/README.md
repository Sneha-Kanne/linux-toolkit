# Day 11: Docker and Cloud Deployment

## Project
Task Manager REST API containerized using Docker and Docker Compose.

## Technologies
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL 16
- Docker
- Docker Compose

## Run locally

1. Create a `.env` file:
   DB_PASSWORD=your_secure_password

2. Build and start:
   docker compose up --build -d

3. Check containers:
   docker compose ps

4. Test the API:
   curl http://localhost:8080/api/tasks

5. Stop containers:
   docker compose down

## Features tested
- Multi-stage Dockerfile
- Application and PostgreSQL containers
- REST API task creation and retrieval
- Environment-based database credentials
- .env excluded from Git
- PostgreSQL data persistence after app restart

## API
Base URL: http://localhost:8080/api/tasks

Endpoints:
- GET /api/tasks
- GET /api/tasks/{id}
- POST /api/tasks
- PUT /api/tasks/{id}
- DELETE /api/tasks/{id}

## Security
Database credentials are supplied through environment variables.
The .env file is excluded from version control.

## Live Deployment
https://fmh-taskmanager.onrender.com
