
# Tour Package API

A simple Spring Boot REST API for managing tour packages.

## Features
- Create Tour Package (POST `/api/tours`)
- List All Tour Packages (GET `/api/tours`)
- Get Tour Package by ID (GET `/api/tours/{id}`)
- Validation & Error Handling

## Setup Instructions

1. Clone the repository:
   ```bash
   git clone https://github.com/Nithikesh1100/simple-tour-api.git
   cd simple-tour-api
   ```

2. Open the project in **IntelliJ IDEA** (or any IDE).

3. Build and run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

4. The API will be available at:

   ```
   http://localhost:8080
   ```

## Testing with Postman

* **Create Tour** → `POST http://localhost:8080/api/tours`
* **List Tours** → `GET http://localhost:8080/api/tours`
* **Get Tour by ID** → `GET http://localhost:8080/api/tours/{id}`

Use JSON request bodies for POST requests (see examples in docs).

## H2 Database Console

Access H2 console at:

```
http://localhost:8080/h2-console
```

JDBC URL: `jdbc:h2:mem:tourdb`
Username: `sa`
Password: *(leave blank)*




