# Simple HTTP API - Backend Developer Java Assessment

## Overview

This is a simple Java Spring Boot HTTP API created for the Type B Digital Backend Developer technical assessment.

The application exposes one endpoint:

```http
GET /hello-world?name=alice
```

The API validates the first letter of the `name` query parameter and returns either a success response or an invalid input error response.

---

## Expected Behavior

### 1. Valid Input

If the first letter of the `name` parameter is in the first half of the English alphabet, from `A` to `M` or `a` to `m`, the API returns HTTP `200 OK`.

Example request:

```http
GET http://localhost:8080/hello-world?name=alice
```

Example response:

```json
{
  "message": "Hello Alice"
}
```

---

### 2. Invalid Input

If the first letter of the `name` parameter is in the second half of the English alphabet, from `N` to `Z` or `n` to `z`, the API returns HTTP `400 Bad Request`.

Example request:

```http
GET http://localhost:8080/hello-world?name=nancy
```

Example response:

```json
{
  "error": "Invalid Input"
}
```

---

### 3. Missing or Empty Input

If the `name` parameter is missing, empty, or blank, the API returns HTTP `400 Bad Request`.

Example request:

```http
GET http://localhost:8080/hello-world
```

Example response:

```json
{
  "error": "Invalid Input"
}
```

---

## Technology Stack

- Java 21
- Spring Boot
- Maven
- JUnit 5
- Spring MockMvc

---


## How to Run the Application

### Prerequisites

Make sure the following are installed:

- Java 17 or later
- Maven

Check Java version:

```bash
java -version
```

Check Maven version:

```bash
mvn -version
```

---

### Run using Maven

From the project root directory, run:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

---

## How to Test the API Manually

### Valid request

```bash
curl "http://localhost:8080/hello-world?name=alice"
```

Expected response:

```json
{
  "message": "Hello Alice"
}
```

---

### Invalid request

```bash
curl "http://localhost:8080/hello-world?name=nancy"
```

Expected response:

```json
{
  "error": "Invalid Input"
}
```

---

### Missing name parameter

```bash
curl "http://localhost:8080/hello-world"
```

Expected response:

```json
{
  "error": "Invalid Input"
}
```

---

## How to Run Tests

From the project root directory, run:

```bash
mvn test
```

The test suite includes:

- Service-level unit tests for validation and formatting logic
- Controller-level tests using MockMvc for HTTP status codes and JSON responses

---

## Test Coverage

The tests verify the following scenarios:

- Valid names starting with `A-M` or `a-m`
- Invalid names starting with `N-Z` or `n-z`
- Missing `name` parameter
- Empty `name` parameter
- Blank `name` parameter
- Names with leading and trailing spaces
- Name formatting for successful responses

---

## Assumptions

- The validation is based on the first non-space character of the `name` parameter.
- Leading and trailing spaces are ignored.
- Names starting with `A-M` or `a-m` are valid.
- Names starting with `N-Z` or `n-z` are invalid.
- Missing, empty, or blank name values are invalid.
- The API returns a simple JSON response without additional metadata to keep the solution focused and simple.

---

## Design Decisions

- Spring Boot was used to create a clean and maintainable REST API structure.
- Business logic was placed in a service class to keep the controller simple.
- DTO records were used for clear and consistent JSON responses.
- MockMvc was used to test the controller behavior without starting a full server.
- The solution avoids unnecessary complexity such as databases, authentication, or external services because the assessment focuses on correctness, simplicity, and code quality.

