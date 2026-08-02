# Menagarium

A small Java 17 / Spring Boot 3.5.16 learning project that models a zoo with explicit OOP examples. Phase 1 is an in-memory read-only web slice; the CSV files remain source data for a later adapter.

Prerequisites: Java 17 and no global Maven installation (the Maven Wrapper is included). In Eclipse, choose **File > Import > Maven > Existing Maven Projects**, select this repository, then run `MenagariumApplication` as a Java application.

Run tests with `./mvnw test`; run the service with `./mvnw spring-boot:run`. Endpoints: `GET /api/animals`, `GET /api/animals/tiger`, and `GET /api/zoo` at `http://localhost:8080`.
