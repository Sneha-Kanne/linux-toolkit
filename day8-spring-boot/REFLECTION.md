# Day 8 Reflection

1. What I learned:
I learned how to create REST API endpoints using Spring Boot and how GET, POST, PUT and DELETE operations work.

2. Error encountered:
Initially, POST requests returned HTTP 400 because the task ID was a primitive int and the JSON request did not include an ID.

3. How I fixed it:
I changed the ID field from int to Integer so that it could accept null before the server assigned an ID.

4. What I understood:
A REST API allows clients to communicate with a backend using HTTP methods and JSON data.
