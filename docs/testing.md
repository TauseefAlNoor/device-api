# Testing Documentation

## Overview

This document describes the testing strategy for the Device API project.
The goal is to ensure that the application works correctly, handles
errors gracefully, and meets business requirements.

------------------------------------------------------------------------

## Testing Types

### 1. Unit Tests

-   Test individual methods or classes in isolation.
-   Use **JUnit 5** and **Mockito** for mocking dependencies.
-   Example:
    -   `DeviceServiceTest` tests the business logic in
        `DeviceServiceImpl`.
    -   Focus on:
        -   Creating a device
        -   Updating a device
        -   Fetching a single or multiple devices
        -   Handling invalid inputs

### 2. Integration Tests

-   Test how multiple components interact with each other.
-   Use **Spring Boot Test** with an **embedded database** (H2) or MySQL
    Testcontainers.
-   Example:
    -   `DeviceControllerTest` tests REST endpoints.
    -   Verify HTTP responses, status codes, and JSON payloads.

### 3. Repository Tests

-   Validate JPA queries.
-   Use **Spring Data JPA** with Testcontainers (MySQL) or H2 fallback.
-   Example:
    -   `DeviceRepositoryTest` tests:
        -   `findByBrand`
        -   `findByState`

### 4. End-to-End (E2E) Tests

-   Optional full flow tests using **REST Assured** or **Postman**.
-   Validate:
    -   API contracts
    -   Error responses
    -   Database persistence

------------------------------------------------------------------------

## Test Coverage

Ensure critical paths are covered: - CRUD operations - Business rules
(device lifecycle, state restrictions) - Error handling - Validation
annotations - Service/repository interaction

------------------------------------------------------------------------

## Test Naming Conventions

Use clear expressive naming:

    shouldCreateDeviceWhenValidInput()
    shouldReturnDeviceWhenIdExists()
    shouldThrowExceptionWhenDeviceNotFound()
    shouldNotDeleteDeviceWhenInUse()

Format:\
`should_<expected_behavior>_when_<condition>()`

------------------------------------------------------------------------
