# Device Management API

**Version:** 1.0.0  
**Base URL:** `http://localhost:8080/api/devices`

This Spring Boot application provides a RESTful API to create, update, fetch, and delete devices. The API supports filtering devices by brand and state and implements DTOs, Builder pattern, Swagger/OpenAPI, and TDD-tested layers.

---

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Best Practices & Design](#best-practices--design)
- [Error Handling](#error-handling)
- [Future Improvements](#future-improvements)

---

## Features

- Create new devices (ID auto-generated)
- Fully or partially update devices
- Fetch single or all devices
- Fetch devices by brand or state
- Delete a device (cannot delete if in use)
- TDD-tested service and controller layers
- Swagger/OpenAPI 3 documentation
- DTO mapping with Builder pattern for immutability

---

## Technology Stack

- **Language:** Java 21+
- **Framework:** Spring Boot
- **Database:** H2 (development), MySQL
- **Testing:** JUnit 5, Mockito, MockMvc
- **Build Tool:** Maven
- **Documentation:** OpenAPI / Swagger

---

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/device_api/
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Request & Response DTOs
│   │   ├── exception/       # Custom exceptions
│   │   ├── mapper/          # Entity-DTO mappers
│   │   ├── model/           # JPA entities
│   │   ├── repository/      # Spring Data repositories
│   │   └── service/         # Service interfaces and implementations
│   └── resources/
│       ├── application.yml  # Configuration
│       └── db/migration/    # Flyway migrations
└── test/
    └── java/com/example/device_api/
        ├── controller/      # Controller tests
        └── service/         # Service tests

```

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- Optional: MySQL/PostgreSQL for production

### Steps

1. Clone the repository:

```bash
git clone https://github.com/yourusername/device-api.git
cd device-api
```
2. Build the Project
```bash
mvn clean install
```

3. Run the application:
## 🚀 How to Run the Application

This project can be run in multiple ways depending on your environment:
- Local (without Docker)
- Docker (standalone)
- Docker Compose (recommended)

---

## **Option 1 — Run Locally (Without Docker)**

### **1. Clone the repository**
```bash
git clone https://github.com/yourusername/device-api.git
cd device-api

```
2. Build the Project
```bash
mvn clean install
```
3. Run the Spring Boot application
```bash
mvn spring-boot:run
```

## **Option 2 — Run Docker image **
1. Build Docker image
```bash
docker build -t device-api
```
2. Run the container
```bash
docker run -p 8080:8080 device-api
```
## **Option 3 — Run Using Docker Compose (Recommended) **
This mode automatically runs:
✔ MySQL
✔ Device API

1. Start the full stack
```bash
docker-compose up --build
```
2. Access the application

- API: http://localhost:8080
- MySQL: localhost:3306


- Access API at: [http://localhost:8080/api/devices](http://localhost:8080/api/devices)
- Swagger/OpenAPI docs: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) or [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## API Documentation

### API Endpoints

| Method | Endpoint                       | Description                          | Request Body         |
|--------|--------------------------------|--------------------------------------|-------------------|
| POST   | `/api/devices`                 | Create a new device                   | JSON (DeviceDTO)  |
| GET    | `/api/devices`                 | Fetch all devices                     | -                 |
| GET    | `/api/devices/{id}`            | Fetch device by ID                     | -                 |
| GET    | `/api/devices/brand/{brand}`   | Filter devices by brand               | -                 |
| GET    | `/api/devices/state/{state}`   | Filter devices by state               | -                 |
| PUT    | `/api/devices/{id}`            | Full update of device                 | JSON (DeviceDTO)  |
| PATCH  | `/api/devices/{id}`            | Partial update (JSON Merge Patch)     | JSON Patch        |
| DELETE | `/api/devices/{id}`            | Delete device (if not in use)         | -                 |

---

### Example: Create Device

**Request:**

```json
{
  "name": "Thermostat A1",
  "brand": "Acme",
  "state": "AVAILABLE"
}
```
**Response:**

```json
{
  "id": 1,
  "name": "Thermostat A1",
  "brand": "Acme",
  "state": "AVAILABLE",
  "creationTime": "2025-11-27T12:00:00"
}
```
- Note: id is auto-generated; do not include in request.

## Testing

Run unit tests:

```bash
  
  mvn test
```

- Tests cover service layer (Mockito) and controller layer (MockMvc)

- Includes happy-path and exception scenarios
## Best Practices & Design

- DTOs for request/response separation
- Builder pattern ensures immutability
- Service layer contains business logic; controller is thin
- Custom exceptions with meaningful messages
- OpenAPI for production-ready API documentation
- Flyway migrations for database versioning

---

## Error Handling

- **404:** Device not found
- **400:** Invalid request or path variable missing
- **409:** Device in use (cannot delete)

---

## Future Improvements

- Add authentication & authorization (JWT/OAuth2)
- Add pagination and sorting for GET endpoints
- Add caching for frequently requested endpoints
- Add metrics & health monitoring with Spring Boot Actuator
- Add validation for input variables
- Add logging
- Add regex for input values like name, brand etc. based on requirement
- Multiple environments: safer deployment, config separation, secrets management. 
- Internationalization: supports multi-language clients. 
- Enhanced documentation: better developer experience, easier adoption, and maintainability. 
- Scalable foundation for CI/CD, monitoring, and future feature extensions.
- Add more test coverage
