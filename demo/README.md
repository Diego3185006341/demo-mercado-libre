# Mercado Libre Item API (Backend Demo)

## Overview
This project is a backend API that provides item details inspired by Mercado Libre.
It includes endpoints to retrieve all items and a single item by ID.
The API is implemented with Spring Boot, follows layered architecture, and includes unit tests and OpenAPI documentation.

## Features
- Retrieve item by ID: `/api/items/{id}`
- Retrieve all items: `/api/items/AllItems`
- Layered architecture: Controller → Service → Repository
- Unit tests for all layers
- Error handling with `@RestControllerAdvice`
- OpenAPI documentation (`openapi.yaml`)

## Tech Stack
- Java 17
- Spring Boot 3.5.5
- Lombok
- Jackson (JSON serialization)
- JUnit 5 + Mockito (unit testing)

## API Documentation
- OpenAPI YAML: `openapi.yaml` which is located in src/main/resources
- Swagger UI: `http://localhost:8080/swagger-ui.html` (when running)
