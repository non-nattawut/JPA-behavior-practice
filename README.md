# Database Behavior Practice

This project is a practical laboratory for experimenting with and understanding how **Spring Data JPA** and **Hibernate** behave under various conditions. 

## Purpose
The primary goal is to study the inner workings of JPA persistence:
* **Persistence Context:** Understanding the first-level cache and object identity.
* **Dirty Checking:** How and when changes to managed entities are synchronized with the database.
* **Transactional Boundaries:** The critical role of `@Transactional` in entity management and lifecycle.

## Key Features
- **API Experiments:** Endpoints designed to demonstrate specific JPA behaviors (e.g., transaction-scoped entity identity vs. detachment).
- **Schema Management:** Automated table creation using `schema.sql` on every application startup.
- **DTO Mapping:** Implementation of MapStruct for clean decoupling of API models from database entities.

## Getting Started
Due to current platform limitations, please execute all build and test commands manually in your local terminal:

```bash
./mvnw clean compile
./mvnw test
```