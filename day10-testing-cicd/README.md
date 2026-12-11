# Day 10 - Testing and CI/CD

[![Java CI](https://github.com/Sneha-Kanne/linux-toolkit/actions/workflows/ci.yml/badge.svg)](https://github.com/Sneha-Kanne/linux-toolkit/actions/workflows/ci.yml)

## Project
Automated testing for the Spring Boot Task Manager API.

## Testing
- JUnit 5 for unit testing.
- Mockito for service unit tests.
- MockMvc for controller testing.
- Four service tests and two controller tests, including a missing-task DELETE test.

## CI/CD
GitHub Actions automatically runs Maven tests on every push and pull request.

## Run tests
`./mvnw test`

## Result
All five tests passed locally and the GitHub Actions workflow succeeded.
