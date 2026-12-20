# EthioTour Backend API

Multi-module Spring Boot REST API powering the EthioTour React web frontend (`../frontend`) and API consumers following a strict layered Clean Architecture.

## Tech Stack

- **Java**: 21 LTS
- **Spring Boot**: 4.2.0 (multi-module Maven: `domain`, `service`, `repository`, `controller`)
- **Build**: Maven Wrapper (`./mvnw` / `mvnw.cmd`)
- **Web & Validation**: Spring Web MVC, Jakarta Bean Validation
- **Persistence**: Spring Data JPA, MySQL (`mysql-connector-j`), Flyway (`flyway-mysql`)
- **Security**: Spring Security + stateless HMAC-SHA256 JWT (`jjwt`) & BCrypt
- **AI Integration**: Gemini API client for the Guzo AI Travel Guide
- **API Docs**: Springdoc OpenAPI / Swagger UI

## Architecture Overview

```text
EthioTour React Frontend (../frontend) & HTTP Clients
        │  HTTP / JSON (/api/v1/...)
        ▼
controller/   (controller/, security/, config/, dto/, exception/)
        │  calls business use cases
        ▼
service/      (service/, service/repository/ port interfaces)
        │  uses persistence abstractions
        ▼
repository/   (repository/, entity/, jpa/, specification/, db/migration/) ──► MySQL
        │
        ▼ (used by service & repository)
domain/       (domain/model/, domain/valueobject/, domain/enums/, domain/exception/)
```

### Module Responsibilities

- **`domain/`**: Framework-agnostic domain models, value objects, enums, and `DomainException` types.
- **`service/`**: Coordinates business use cases, transaction boundaries (`@Transactional`), and repository port interfaces without HTTP, DTO, or JPA coupling.
- **`repository/`**: Implements persistence ports using Spring Data JPA (`jpa/`, `specification/`), JPA `@Entity` classes (`entity/`), and Flyway MySQL migrations (`src/main/resources/db/migration/`).
- **`controller/`**: Exposes `/api/v1/...` REST endpoints, JWT authentication & stateless security filters (`security/`, `config/`), request/response DTOs (`dto/request/`, `dto/response/`), unified `ApiResponse<T>` envelopes, `GlobalExceptionHandler`, and the Spring Boot entry point.

## Project Structure

```text
backend/
├── domain/
│   └── src/main/java/com/ethiotour/backend/domain/
│       ├── enums/
│       ├── exception/
│       ├── model/
│       └── valueobject/
├── service/
│   └── src/main/java/com/ethiotour/backend/service/
│       ├── repository/        # Persistence port interfaces
│       └── *Service.java
├── repository/
│   └── src/main/
│       ├── java/com/ethiotour/backend/repository/
│       │   ├── entity/
│       │   ├── jpa/
│       │   ├── specification/
│       │   └── Jpa*Repository.java
│       └── resources/db/migration/   # Flyway MySQL SQL migrations (V1..V8+)
├── controller/
│   └── src/main/
│       ├── java/com/ethiotour/backend/
│       │   ├── config/        # Security, CORS, JWT, and OpenAPI configuration
│       │   ├── security/      # Stateless JWT provider, filters, and principal adapters
│       │   ├── controller/    # REST controllers (/api/v1/...)
│       │   ├── dto/           # request/ and response/ DTOs (ApiResponse, PagedResponse)
│       │   ├── exception/     # Global REST exception handler
│       │   └── BackendApplication.java
│       └── resources/
│           ├── application.yml
│           ├── application-dev.yml
│           └── application-prod.yml
├── .env.example
└── pom.xml
```

## Configuration

Copy `.env.example` to `.env` (or export environment variables directly) and configure MySQL and security settings:

```bash
cp .env.example .env
```

Key environment variables:
- `SPRING_PROFILES_ACTIVE`: `dev` (default) or `prod`
- `SERVER_PORT`: HTTP port (default `8080`)
- `DB_URL`: MySQL JDBC URL (default `jdbc:mysql://localhost:3306/ethiotour?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&createDatabaseIfNotExist=true`)
- `DB_USERNAME`: MySQL username (default `root`)
- `DB_PASSWORD`: MySQL password
- `FLYWAY_ENABLED`: `true` by default (runs migrations `V1`–`V8+` automatically on startup)
- `CORS_ALLOWED_ORIGINS`: Comma-separated allowed client origins (default `http://localhost:3000,http://localhost:5173`)
- `JWT_SECRET`: HMAC-SHA256 signing secret (**required**, minimum 32 characters in non-test profiles)
- `JWT_ACCESS_EXPIRATION_MS`: Access token TTL in ms (default `900000` / 15 min)
- `JWT_REFRESH_EXPIRATION_MS`: Refresh token TTL in ms (default `604800000` / 7 days)
- `GEMINI_API_KEY`: Google Gemini API key for the Guzo AI Travel Guide
- `GEMINI_MODEL`: Gemini model identifier (default `gemini-flash-latest`)
- `GEMINI_BASE_URL`: Gemini API base URL (default `https://generativelanguage.googleapis.com/v1beta`)
- `SWAGGER_ENABLED`: Controls Swagger in `prod` (always enabled in `dev`)

## Running & Testing

Run all unit, integration, and architecture tests across all 4 modules (uses an in-memory H2 database via the `test` profile):

```bash
cd backend
./mvnw.cmd test   # Windows
./mvnw test       # macOS/Linux
```

Run the application (requires MySQL reachable at `DB_URL` and a 32+ char `JWT_SECRET`):

```bash
cd backend
./mvnw.cmd -pl controller spring-boot:run   # Windows
./mvnw -pl controller spring-boot:run       # macOS/Linux
```

## Key Endpoints

- **Health Check**: `GET /api/v1/health`
- **Actuator Health**: `GET /actuator/health`
- **Swagger UI** (`dev` profile): `GET /swagger-ui.html`
- **OpenAPI Spec** (`dev` profile): `GET /v3/api-docs`
