# Milestone 1: Project Initialization and Discovery Server

## Objective

Create the root Maven parent project, configure shared dependency management, establish the service folder structure, add Git initialization guidance, and implement the Eureka Discovery Server.

## Architecture

The root project is a Maven aggregator. It owns platform-wide Java, Spring Boot, and Spring Cloud versions so every service can inherit the same dependency policy. The Discovery Server is the first runtime service and acts as the local service registry for future microservices.

## Files Created

- `pom.xml`: Maven parent project and dependency management.
- `common-library/pom.xml`: Shared library module for reusable contracts.
- `common-library/src/main/java/com/ecommerce/common/api/ApiResponse.java`: Standard response envelope.
- `discovery-server/pom.xml`: Eureka server module build file.
- `discovery-server/src/main/java/com/ecommerce/discovery/DiscoveryServerApplication.java`: Spring Boot entry point with Eureka enabled.
- `discovery-server/src/main/resources/application.yml`: Runtime configuration.
- `discovery-server/Dockerfile`: Container image definition.
- `docker-compose.yml`: Local runtime definition for the Discovery Server.
- `.gitignore`: Ignore rules for Java, IDE, and local environment artifacts.
- `docs/git-workflow.md`: Git initialization and commit guidance.

## Dependencies

- `spring-cloud-starter-netflix-eureka-server`: Starts the Eureka service registry.
- `spring-boot-starter-actuator`: Exposes operational endpoints such as health and info.
- `micrometer-registry-prometheus`: Exposes Prometheus-compatible metrics.
- `spring-boot-starter-test`: Provides JUnit 5, AssertJ, Mockito, and Spring test support.

## Configuration

- `server.port`: Defaults to `8761`, the standard Eureka dashboard port.
- `spring.application.name`: Names the service `discovery-server`.
- `eureka.client.register-with-eureka=false`: Prevents the registry from registering itself.
- `eureka.client.fetch-registry=false`: Prevents the registry from fetching a registry from itself.
- `management.endpoints.web.exposure.include`: Publishes `health`, `info`, and `prometheus`.

## Code Explanation

### `DiscoveryServerApplication.java`

- `package com.ecommerce.discovery;`: Places the application in the discovery service namespace.
- `import org.springframework.boot.SpringApplication;`: Imports Spring Boot's launcher utility.
- `import org.springframework.boot.autoconfigure.SpringBootApplication;`: Imports the annotation that enables component scanning and auto-configuration.
- `import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;`: Imports the annotation that turns this Spring Boot app into a Eureka registry.
- `@EnableEurekaServer`: Enables Eureka server behavior.
- `@SpringBootApplication`: Marks this class as the Spring Boot application root.
- `public class DiscoveryServerApplication {`: Declares the application entry-point class.
- `public static void main(String[] args) {`: Defines the JVM entry point.
- `SpringApplication.run(DiscoveryServerApplication.class, args);`: Starts the Spring application context and embedded web server.
- `}`: Ends the `main` method.
- `}`: Ends the class.

### `ApiResponse.java`

- `package com.ecommerce.common.api;`: Places shared API contracts in the common library namespace.
- `import java.time.Instant;`: Imports the timestamp type used in the response envelope.
- `public record ApiResponse<T>(...`: Declares an immutable generic response DTO.
- `boolean success`: Carries success or failure state.
- `String message`: Carries a human-readable response message.
- `T data`: Carries the typed response payload.
- `Instant timestamp`: Carries the response creation time.
- `success(...)`: Builds a successful response with the current timestamp.
- `failure(...)`: Builds a failed response with the current timestamp.

### `application.yml`

- `server.port`: Uses `SERVER_PORT` when present and defaults to `8761`.
- `server.shutdown=graceful`: Allows in-flight requests to finish during shutdown.
- `spring.application.name`: Registers the service name used by logs and future discovery clients.
- `spring.lifecycle.timeout-per-shutdown-phase`: Caps graceful shutdown waiting time.
- `eureka.instance.hostname`: Uses an environment override for Docker networking.
- `eureka.client.register-with-eureka=false`: Keeps the registry from registering itself as an app.
- `eureka.client.fetch-registry=false`: Avoids unnecessary registry polling by the server.
- `eureka.client.service-url.defaultZone`: Defines the registry endpoint future clients will use.
- `eureka.server.enable-self-preservation=true`: Reduces accidental mass eviction during temporary network issues.
- `management.endpoints.web.exposure.include`: Exposes health, info, and Prometheus metrics.
- `management.endpoint.health.probes.enabled=true`: Enables readiness and liveness style health probes.
- `info.app`: Adds readable service metadata to the Actuator info endpoint.

## Run Locally

From the root project:

```bash
mvn clean package
mvn -pl discovery-server spring-boot:run
```

Open:

```text
http://localhost:8761
```

Run with Docker Compose:

```bash
mvn clean package
docker compose up --build discovery-server
```

## Test

```bash
mvn test
```

## Common Errors

- `JAVA_HOME` points to Java 17 or older: install Java 21 and update `JAVA_HOME`.
- Port `8761` is already in use: stop the existing process or set `SERVER_PORT`.
- Docker build cannot find the jar: run `mvn clean package` before `docker compose up --build`.
