# EthioTour

Full-stack Ethiopian tourism discovery, trip planning, and booking platform structured as a clean monorepo.

## Repository Structure

```text
EthioTour/
├── frontend/   # React 19 + Vite + Bootstrap 5 + React Router application
├── backend/    # Java 21 + Spring Boot 4.2.0 REST API (PostgreSQL, JPA, Flyway, JWT, OpenAPI)
├── CONTRIBUTING.md
└── README.md
```

## Frontend (`./frontend`)

```bash
cd frontend
npm install
npm run dev
```

Verify data integrity, linting, and production build:

```bash
node scripts/verifyData.mjs
npm run lint
npm run build
```

## Backend (`./backend`)

Requires Java 21+ (and PostgreSQL 15+ for `dev`/`prod` profiles; tests run with H2 PostgreSQL mode).

```bash
cd backend
./mvnw.cmd test          # Windows
./mvnw.cmd spring-boot:run
```

For full backend configuration, profiles, and package details, see [backend/README.md](backend/README.md).
