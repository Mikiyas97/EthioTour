# EthioTour

EthioTour backend REST API and workspace foundation, structured with a clean separation between the Spring Boot backend (`./backend`) and independently developed frontend clients (web and desktop).

## Repository Structure

```text
EthioTour/
├── backend/    # Java 21 + Spring Boot 4.2.0 REST API (PostgreSQL, JPA, Security, OpenAPI)
└── README.md
```

## Architecture

The backend follows a modified layered architecture inspired by Clean Architecture:

- **Presentation (`controller/`, `dto/response/`, `exception/`)**: Versioned REST endpoints (`/api/v1/...`), validation, unified `ApiResponse` JSON envelopes, and global exception handling.
- **Business — Service (`service/`)**: Business use cases and transaction boundaries, decoupled from HTTP and SQL.
- **Business — Repository (`repository/`)**: Persistence boundaries using Spring Data JPA and PostgreSQL.
- **Domain (`domain/`)**: Framework-independent domain rules, value objects, enums, and domain exceptions.

## Getting Started

### Prerequisites

- Java 21+
- PostgreSQL 15+ (for running the app locally with `dev`/`prod` profiles)

### Run Tests

```bash
cd backend
./mvnw.cmd test   # Windows
./mvnw test       # macOS/Linux
```

### Run the Backend

1. Copy `backend/.env.example` to `backend/.env` (or export the variables) and set your PostgreSQL credentials.
2. Start the server:

```bash
cd backend
./mvnw.cmd spring-boot:run
```

3. Verify endpoints:
   - Health check: `GET http://localhost:8080/api/v1/health`
   - Swagger UI (`dev` profile): `http://localhost:8080/swagger-ui.html`
   - OpenAPI spec (`dev` profile): `http://localhost:8080/v3/api-docs`

For full backend configuration, profiles, and package details, see [backend/README.md](backend/README.md).
