# EthioTour Backend API

Spring Boot REST API foundation designed to serve independent web (`jsimsweb`) and desktop (`jsimsdesktop`) clients following a modified layered architecture.

## Tech Stack

- **Java**: 21 LTS
- **Spring Boot**: 4.2.0
- **Build**: Maven (`./mvnw` / `mvnw.cmd`)
- **Web & Validation**: Spring Web MVC, Jakarta Bean Validation
- **Persistence**: Spring Data JPA, PostgreSQL, Flyway (ready for migrations)
- **Security**: Spring Security (stateless baseline)
- **API Docs**: Springdoc OpenAPI / Swagger UI

## Architecture Overview

```text
External Clients (jsimsdesktop / jsimsweb)
        │  HTTP / JSON (/api/v1/...)
        ▼
Presentation Layer (controller/, dto/, exception/)
        │  calls use cases
        ▼
Business Layer — Service (service/)
        │  uses persistence abstractions
        ▼
Business Layer — Repository (repository/) ──► PostgreSQL
        │
        ▼ (used by Service & Repository)
Domain Layer (domain/valueobject/, domain/enums/, domain/exception/)
```

### Layer Responsibilities

- **Presentation (`controller/`, `dto/response/`, `exception/`)**: Exposes `/api/v1/...` endpoints, validates input, maps responses to `ApiResponse<T>` DTOs, and translates domain/validation errors via `GlobalExceptionHandler`.
- **Service (`service/`)**: Coordinates business use cases and transaction boundaries (`@Transactional`) without HTTP or SQL details.
- **Repository (`repository/`)**: Encapsulates Spring Data JPA / PostgreSQL data access behind clean interfaces for services.
- **Domain (`domain/`)**: Holds framework-agnostic domain rules, value objects, enums, and `DomainException` types. Once domain entities are defined, they belong in `domain/model/` and DTO mappers in `mapper/`.

## Project Structure

```text
backend/
├── src/
│   ├── main/
│   │   ├── java/com/ethiotour/backend/
│   │   │   ├── config/        # Security, CORS, and OpenAPI configuration
│   │   │   ├── security/      # Stateless JWT provider, filters, and principal adapters
│   │   │   ├── controller/    # REST controllers (/api/v1/...)
│   │   │   ├── service/       # Business use cases & transaction boundaries
│   │   │   ├── repository/    # Persistence interfaces & JPA implementations
│   │   │   ├── domain/        # Core rules, value objects, enums, exceptions
│   │   │   ├── dto/response/  # API response envelopes & DTOs
│   │   │   ├── exception/     # Global REST exception handler
│   │   │   └── BackendApplication.java
│   │   └── resources/
│   │       ├── db/migration/  # Flyway SQL migrations (when enabled)
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       └── application-prod.yml
│   └── test/                  # Unit, integration, and architecture tests
├── .env.example
├── pom.xml
└── README.md
```

## Configuration

Copy `.env.example` to `.env` (or export environment variables directly) and configure PostgreSQL credentials:

```bash
cp .env.example .env
```

Key environment variables:
- `SPRING_PROFILES_ACTIVE`: `dev` (default) or `prod`
- `SERVER_PORT`: HTTP port (default `8080`)
- `DB_URL`: JDBC URL (default `jdbc:postgresql://localhost:5432/ethiotour`)
- `DB_USERNAME`: PostgreSQL username
- `DB_PASSWORD`: PostgreSQL password
- `FLYWAY_ENABLED`: `false` by default until SQL migrations are added to `src/main/resources/db/migration`
- `CORS_ALLOWED_ORIGINS`: Comma-separated allowed client origins
- `SWAGGER_ENABLED`: Controls Swagger in `prod` (always enabled in `dev`)

## Running & Testing

Run all unit, integration, and architecture tests (uses an in-memory H2 database in PostgreSQL mode via the `test` profile):

```bash
cd backend
./mvnw.cmd test   # Windows
./mvnw test       # macOS/Linux
```

Run the application (requires PostgreSQL reachable at `DB_URL`):

```bash
./mvnw.cmd spring-boot:run
```

## Key Endpoints

- **Health Check**: `GET /api/v1/health`
- **Actuator Health**: `GET /actuator/health`
- **Swagger UI** (`dev` profile): `GET /swagger-ui.html`
- **OpenAPI Spec** (`dev` profile): `GET /v3/api-docs`
