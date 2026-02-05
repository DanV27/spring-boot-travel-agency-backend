# Travel Agency Backend – Spring Boot

## Overview
This project is a Spring Boot backend application for a travel booking platform. It provides RESTful APIs to support vacation browsing and a complete checkout workflow, and it is designed to integrate with an existing Angular front end.

The focus of this project is backend architecture, data persistence, and API design, including object-relational mapping, validation, and transactional order processing.

---

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- Spring Data REST
- MySQL
- Lombok
- Maven

---

## Key Features
- RESTful backend built with Spring Boot
- JPA entity modeling with relational mappings:
  - One-to-many, many-to-one, and many-to-many relationships
- MySQL persistence using Hibernate
- Checkout workflow with transactional order processing
- Server-side validation of customer and order data
- Automatic order tracking number generation
- Programmatic seeding of sample customer data without overwriting existing records
- Cross-origin support for frontend integration
- Clean separation of concerns:
  - Controllers
  - Services
  - DAOs (Repositories)
  - Entities
  - Configuration

---

## Domain Model Highlights
- Customer: Stores customer contact and address information
- Cart: Represents an order, including party size, package price, and status
- CartItem: Links a vacation and its selected excursions to a cart
- Vacation: Base travel package with pricing and descriptive data
- Excursion: Optional add-ons associated with a vacation
- Country / Division: Reference data used for customer location

---

## Checkout Flow
1. Customer selects a vacation and optional excursions from the Angular frontend
2. Frontend submits a checkout request to the backend
3. Backend:
   - Validates input
   - Creates and associates cart, cart items, and excursions
   - Generates a unique order tracking number
   - Persists the entire order transactionally
4. Order confirmation is returned to the frontend
5. Database tables reflect the completed purchase

---

## Data Persistence
- All data is stored in a MySQL database
- Hibernate manages entity relationships and cascading saves
- Referential integrity is enforced through foreign keys
- Sample customers are seeded programmatically on startup only when needed

---

## What This Project Demonstrates
- Real-world backend application structure
- Proper use of JPA and Hibernate for relational data modeling
- Transactional service design
- Defensive backend programming for frontend integration
- Clean, maintainable Spring Boot architecture
- Experience working with an existing frontend without modifying it

---

## Notes
- This repository contains backend code only
- The Angular frontend was provided externally and was not modified
- The project is suitable as a portfolio example of backend development using Spring Boot and MySQL

---
