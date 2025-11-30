# Device API --- System Architecture

## 1. Overview

The **Device API** is a RESTful backend application for creating,
updating, querying, and managing devices.\
It is built using **Spring Boot 3** and **Java 21**, following clean,
maintainable architectural patterns suitable for demo.

This document describes the overall system design, components, patterns,
and decisions used in the project.

------------------------------------------------------------------------

## 2. Architecture Pattern

The project follows a **Layered Architecture**, separating
responsibilities across well-defined layers:

-   Controller Layer → Handles HTTP requests\
-   Service Layer → Business logic & validations\
-   Repository Layer → Data access using Spring Data JPA\
-   Model Layer → JPA Entities\
-   DTO Layer → Request/response objects

### Layer Diagram

    ┌─────────────────────────┐
    │        Controller        │ ← REST Endpoints (HTTP)
    └────────────▲────────────┘
                 │
    ┌────────────┴────────────┐
    │         Service          │ ← Business Logic
    └────────────▲────────────┘
                 │
    ┌────────────┴────────────┐
    │       Repository         │ ← JPA Persistence
    └────────────▲────────────┘
                 │
    ┌────────────┴────────────┐
    │        Database          │ ← MySQL
    └─────────────────────────┘

------------------------------------------------------------------------

## 3. Technology Stack

Layer               Technology
  ------------------- -----------------------------
**Language**        Java 21
**Framework**       Spring Boot 3
**Database**        MySQL (prod & dev)
**API Docs**        Springdoc OpenAPI / Swagger
**Build Tool**      Maven
**ORM**             Spring Data JPA (Hibernate)
**Validation**      Jakarta Bean Validation
**Testing**         JUnit 5, Mockito, MockMvc
**Serialization**   Jackson

------------------------------------------------------------------------

## 4. Domain Model

### Device Entity Structure

    Device
    ├─ id: Long
    ├─ name: String
    ├─ brand: String
    ├─ state: AVAILABLE / IN_USE / INACTIVE
    └─ creationTime: LocalDateTime

### Device State Flow

    AVAILABLE → IN_USE → INACTIVE
    ↑                      │
    └───────────────←──────┘

------------------------------------------------------------------------

## 5. REST API Design

The API follows REST guidelines using resource-oriented endpoints.

### Endpoints

-   POST /api/devices\
-   PUT /api/devices/{id}\
-   PATCH /api/devices/{id}\
-   GET /api/devices\
-   GET /api/devices/{id}\
-   GET /api/devices/brand/{brand}\
-   GET /api/devices/state/{state}\
-   DELETE /api/devices/{id}

### DTOs Used

DTO                    Purpose
  ---------------------- ------------------------------------
**DeviceRequestDto**   Input for create/update operations
**DeviceDto**          Output response model
**Device**             Internal entity persisted in DB

------------------------------------------------------------------------

## 6. Error & Validation Architecture

### Central Error Handling

A global exception handler (`GlobalExceptionHandler`) manages:

-   Validation errors\
-   Invalid enum values\
-   Resource not found\
-   Bad JSON patch requests\
-   Illegal arguments

### Error Response Structure

    {
      "timestamp": "2025-01-21T14:32:55",
      "message": "Device not found",
      "path": "/api/devices/7"
    }

------------------------------------------------------------------------

## 7. Database Schema (MySQL)

``` sql
CREATE TABLE device (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  brand VARCHAR(255) NOT NULL,
  state VARCHAR(20) NOT NULL,
  creation_time TIMESTAMP NOT NULL
);
```

------------------------------------------------------------------------

## 8. Testing Architecture

The project follows a **test pyramid** approach:

### 1. Unit Tests

-   Service layer\
-   Validation and utility logic\
-   Enum parsing

### 2. Controller Tests (MockMvc)

-   HTTP request/response validation\
-   Patch request scenarios

### 3. Integration Tests

-   Repository tests (MySQL Testcontainer or H2 fallback)\
-   API flow tests

### Test Structure

    src/test/java/com/example/device_api/
    ├── controller/
    ├── service/
    ├── repository/
    └── integration/

------------------------------------------------------------------------

## 9. Use of Java 21 Features

### ✓ Modern switch expressions

Used for state parsing and enum validation.

### ✓ Pattern matching & improved type handling

Cleaner exception handling.

### ✓ Virtual threads (future optional feature)

Useful for scaling IO-bound operations.

### ✓ Potential record-based DTOs

A future improvement for cleaner immutable models.

------------------------------------------------------------------------

## 10. Future Improvements (Roadmap)

### Short-Term Enhancements

-   Pagination for GET /api/devices\
-   Add caching for frequent read operations\
-   Add metrics & health endpoints

### Long-Term Enhancements

-   Authentication (Keycloak / OAuth2)\
-   Full audit logging\
-   Docker containerization\
-   CI/CD pipeline (GitHub Actions)\
-   Advanced search using Specification API

------------------------------------------------------------------------

# ✔ Summary

This architecture follows modern Spring Boot best practices:

-   Clean layered architecture\
-   DTO-driven API\
-   Strong validation\
-   Centralized error handling\
-   Swagger documentation\
-   Robust testing strategy\
-   Fully MySQL-based persistence\
-   Java 21 enhancements supported
