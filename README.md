# E-Commerce Platform

Cloud-native e-commerce microservices platform built incrementally with Java 21, Spring Boot, Spring Cloud, Maven, Docker, and Docker Compose.

## Current Milestone

Milestone 1 initializes the Maven parent project and implements the Eureka Discovery Server.

## Modules

- `common-library`: Shared contracts and reusable primitives.
- `discovery-server`: Eureka service registry.

Future service folders are present as placeholders and will be implemented milestone by milestone.

## Prerequisites

- Java 21
- Maven 3.9+
- Docker Desktop

## Build and Test

```bash
mvn clean test
```

## Run Discovery Server

```bash
mvn -pl discovery-server spring-boot:run
```

Open the Eureka dashboard at:

```text
http://localhost:8761
```

## Run with Docker Compose

```bash
mvn clean package
docker compose up --build discovery-server
```

## Git

See `docs/git-workflow.md`.
