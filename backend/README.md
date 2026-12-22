# EthioTour Backend API

Multi-module Spring Boot REST API for the EthioTour Ethiopian tourism discovery, trip planning, and booking platform.

## Tech Stack

- **Java**: 21 LTS
- **Spring Boot**: 4.2.0
- **Build**: Maven multi-module (`./mvnw` / `mvnw.cmd`)
- **Web & Validation**: Spring Web MVC, Jakarta Bean Validation
- **Persistence**: Spring Data JPA, MySQL, Flyway (`V1`–`V11` migrations)
- **Security**: Spring Security + stateless JWT
- **AI Travel Guide**: Gemini API client (`GEMINI_API_KEY`)
- **API Docs**: Springdoc OpenAPI / Swagger UI

## Module Structure

```text
backend/
├── domain/       # Core models, enums, value objects, domain exceptions
├── service/      # Business use cases, repository ports, transactions
├── repository/   # JPA entities, Spring Data repositories, Flyway SQL migrations
├── controller/   # REST controllers (/api/v1/...), DTOs, security, config, BackendApplication
├── uploads/      # Local static image assets (/uploads/images/...)
├── .env.example
└── pom.xml
```

## Configuration

Copy `.env.example` to `.env` (or set environment variables) and configure MySQL and JWT:

```bash
cp .env.example .env
```

Key environment variables:
- `SPRING_PROFILES_ACTIVE`: `dev` (default) or `prod`
- `SERVER_PORT`: HTTP port (default `8080`)
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`: MySQL connection settings
- `FLYWAY_ENABLED`: `true` by default
- `JWT_SECRET`: Signing key (32+ characters)
- `CORS_ALLOWED_ORIGINS`: Comma-separated allowed client origins
- `GEMINI_API_KEY`: Optional Gemini API key for the travel guide assistant
- `SWAGGER_ENABLED`: Controls Swagger in `prod` (always enabled in `dev`)

## Running & Testing

Run all unit, integration, and architecture tests (uses an in-memory H2 database via the `test` profile):

```bash
cd backend
./mvnw.cmd test   # Windows
./mvnw test       # macOS/Linux
```

Run the API server (requires MySQL reachable at `DB_URL`):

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
