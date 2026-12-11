# Day 7 - API Explorer Report

## 1. What is an API?

An API (Application Programming Interface) allows two software applications to communicate. A REST API uses HTTP methods to perform operations on resources.

A client sends an HTTP request to a server. The server processes it and returns an HTTP response containing a status code and, often, data in JSON format.

## 2. Requests Tested

| Method | Endpoint | Status | Observation |
|---|---|---|---|
| GET | /posts/1 | 200 OK | Retrieved one post as a JSON object. |
| GET | /posts | 200 OK | Retrieved a collection of posts as a JSON array. |
| GET | /posts?userId=1 | 200 OK | Retrieved 10 posts belonging to user 1. |
| POST | /posts | 201 Created | Created a sample post with ID 101. |
| PATCH | /posts/1 | 200 OK | Updated the title while retaining the other fields. |
| DELETE | /posts/11 | 200 OK | Received an empty JSON object as the response. |

## 3. Understanding JSON

JSON (JavaScript Object Notation) is a format used to exchange data.

- A JSON object contains key-value pairs inside curly brackets `{}`.
- A JSON array contains a list of values inside square brackets `[]`.

The GET `/posts/1` response was a JSON object. The GET `/posts` response was a JSON array containing multiple post objects.

## 4. Query Parameters

In `/posts?userId=1`, `userId=1` is a query parameter. It filters the posts and returns only posts associated with user ID 1.

## 5. HTTP Methods

- GET: Retrieves data.
- POST: Creates a new resource.
- PUT: Replaces an entire resource.
- PATCH: Updates selected fields of a resource.
- DELETE: Deletes a resource.

PUT generally replaces the complete resource, while PATCH changes only the specified fields.

## 6. HTTP Status Codes

- 200 OK: The request succeeded.
- 201 Created: A resource was created successfully.

All six requests returned successful status codes.

## 7. Frontend, Backend and Database

The frontend sends a request to the backend through an API. The backend receives the request, processes the required operation and communicates with the database when necessary. The backend then sends a response to the frontend, which displays the result to the user.

## 8. Reflection

**One thing I understood:** I learned how HTTP methods perform different operations and how to identify JSON objects and arrays in API responses.

**One issue encountered:** I entered extra quotation marks after the query URL while typing a command. The request still returned 200 OK, and I verified the filtered response.

**How I checked it:** I inspected the HTTP status code and response body for each request.

## 9. Practice API

I used JSONPlaceholder (https://jsonplaceholder.typicode.com/) to practise REST API requests. It is a testing API, so write operations are simulated and are not permanently saved to a real database.
