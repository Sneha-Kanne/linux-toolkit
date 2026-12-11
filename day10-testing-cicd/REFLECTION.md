# Day 9 Reflection

I converted the Day 8 Task Manager API from an in-memory list to a database-backed application using Spring Data JPA and H2.

I learned:
- How JPA entities represent database tables.
- How JpaRepository provides database operations.
- How the service layer separates business logic from the controller.
- How validation prevents empty task titles.
- How exception handling returns appropriate HTTP error responses.
- How file-based H2 storage preserves data after an application restart.

I tested CRUD operations, status filtering, invalid input, missing task IDs, and database persistence. After restarting the application, the previously saved task was still available.
