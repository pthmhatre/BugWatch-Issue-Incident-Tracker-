# BugWatch — Issue & Incident Tracker (Java/Spring Boot)

This project is designed to showcase:
- Java + Spring Boot REST API
- Relational DB (H2 for local quick run; Postgres via Docker)
- Validation, defensive coding, centralized error handling
- Caching (Redis in Docker profile)
- Actuator metrics and Prometheus endpoint
- Automated tests (basic sample included)
- Docker/Docker Compose for full stack

## Quick Start (no Docker; H2 in-memory)

Requirements: JDK 21 + Maven

```bash
mvn clean spring-boot:run
```

Open:
- Create issue: 
  ```bash
  curl -X POST http://localhost:8080/api/v1/issues     -H "Content-Type: application/json"     -d '{"title":"Login error","description":"NPE on submit"}'
  ```
- List issues:
  ```bash
  curl http://localhost:8080/api/v1/issues
  ```
- Health & metrics:
  - http://localhost:8080/actuator/health
  - http://localhost:8080/actuator/prometheus

## Full Stack with Docker (Postgres + Redis)

Requirements: Docker + Docker Compose

```bash
mvn -DskipTests package
docker compose up --build
```

API runs at http://localhost:8080 (uses profile `docker`).

## Run tests

```bash
mvn clean verify
```

## Notes
- Default profile uses H2 and disables Flyway for fast iteration.
- Docker profile enables Flyway and uses Postgres + Redis.
- Extend with more entities (Comment, Label) as needed.
