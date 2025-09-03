# Running the Mercado Libre Item API

## Overview
This project is a backend API that provides item details inspired by Mercado Libre.
It includes endpoints to retrieve all items and a single item by ID.
The API is implemented with Spring Boot, follows layered architecture, and includes unit tests and OpenAPI documentation.

## Prerequisites
- Java 17 or higher
- Maven
- IDE: IntelliJ

## Steps to Run

1. **Build the project**
   Unzip the project file, Open an IDE and afterward click on File/Open select file

2. build the project with maven in the IDE and find within src/main MercadoLibreApplication and Right-click
and click run application will start in http://localhost:8080.

3. API Endpoint
   Get item by ID
     GET /api/items/{id}
     Replace {id} with the item's ID to get details of a single item.

   Get all items
     GET /api/items/AllItems
     Returns a list of all items.

4. API Documentation
     Swagger UI (interactive docs): http://localhost:8080/swagger-ui.html
     OpenAPI spec (YAML/JSON): http://localhost:8080/v3/api-docs.yaml, http://localhost:8080/v3/api-docs

## NOTES
    This version assumes the reviewer will **unzip your project and run it locally**, so no Git instructions are needed.  