# EthioTour

**EthioTour** is a full-stack Ethiopian tourism discovery, trip planning, and simulated booking platform. It combines a React 19 Single-Page Application with a multi-module Spring Boot 4 REST API, PostgreSQL persistence, Supabase image storage, and an AI-powered travel guide (**Guzo**).

---

## Key Features

- **Public Tourism Discovery:** Browse Ethiopian destinations, cultural & nature experiences, seasonal festivals/events, food & culture highlights, multi-day tour packages, and hotels/lodges with category/region/budget filters, photo galleries, traveler reviews, and interactive Leaflet maps.
- **Traveler Workspace & Simulated Bookings:** JWT-authenticated account hub (`/account/*`) to save favorites, build printable day-by-day multi-stop trip itineraries, submit and track simulated tour or hotel bookings, and manage `ETB`/`USD` display preferences.
- **Guzo AI Travel Guide:** Persistent floating chat assistant backed by `/api/v1/travel-guide/ask` (Gemini integration) with prompt chips, persisted conversation history, and XSS-safe Markdown rendering.
- **Admin Management Console:** Role-protected dashboard (`/admin/*`) for KPI monitoring, destination/tour/hotel/experience/event CRUD, publish visibility toggles, image uploads, booking status workflows, user inspection/status management, and homepage curation.

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Frontend** (`./frontend`) | React 19, Vite 8, React Router 7, Bootstrap 5, Leaflet (`1.9.4`), Lucide React, Oxlint |
| **Backend** (`./backend`) | Java 21, Spring Boot 4.2.0 (`domain`, `service`, `repository`, `controller`), Spring Security + JWT (`jjwt`), Spring Data JPA, Springdoc OpenAPI |
| **Database & Storage** | PostgreSQL, Flyway migrations (`V1`–`V13`), H2 (`test` profile), Supabase Storage (`ethiotour-images`) |
| **AI Integration** | Google Gemini API (`GEMINI_API_KEY`) for the Guzo travel assistant |
| **DevOps & Deployment** | Multi-stage Docker builds, Nginx (`frontend/Dockerfile`), Render (`render.yaml`), GitHub Actions CI/CD |

---

## Repository Structure

```text
EthioTour/
├── .github/
│   ├── workflows/ci-cd.yml     # Backend test/build, Frontend lint/build, and deploy hooks
│   └── pull_request_template.md
├── frontend/                   # React + Vite SPA (dev server on :5173)
│   ├── src/                    # Components, contexts, layouts, pages, services, styles
│   ├── Dockerfile              # Standalone Node 20 + Nginx 1.27 Alpine container
│   ├── nginx.conf.template     # /api/ reverse proxy and SPA fallback config
│   └── vite.config.js          # Local dev proxy (/api -> http://localhost:8080)
├── backend/                    # Multi-module Spring Boot REST API (default port :8080)
│   ├── domain/                 # Core models, enums, value objects, domain exceptions
│   ├── service/                # Business use cases, repository ports, transactions
│   ├── repository/             # JPA entities, Spring Data repositories, Flyway migrations (V1–V13)
│   ├── controller/             # REST controllers (/api/v1/...), DTOs, JWT security, OpenAPI config
│   ├── Dockerfile              # Standalone backend container
│   └── .env.example            # Environment variable template
├── Dockerfile                  # Unified build: bundles frontend/dist into Spring Boot static assets
├── render.yaml                 # Render deployment blueprint
├── schema.md                   # Detailed database schema & constraints reference
├── DOCUMENTATION.md            # Software Engineering project report
├── frontenddoc.md              # Frontend technical documentation
└── CONTRIBUTING.md             # Branching, commit, PR, and Flyway guidelines
```

---

## Database Schema

The database consists of **19 tables** managed by Flyway migrations (`V1`–`V13`) targeting PostgreSQL (with H2 in PostgreSQL mode for automated tests).

See [schema.md](schema.md) for full column definitions, constraints, indexes, and polymorphic references.

---

## Quick Start

### Prerequisites

- **Java 21+** (JDK)
- **Node.js 20+** and **npm**
- **PostgreSQL 15+** (local instance or hosted, e.g., Supabase PostgreSQL)

### 1. Configure Environment (`./backend`)

Copy the example environment file and configure your database credentials and JWT secret (32+ characters):

```bash
cp backend/.env.example backend/.env
```

Key variables in `backend/.env`:

| Variable | Purpose |
| :--- | :--- |
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | PostgreSQL JDBC connection settings |
| `JWT_SECRET` | HMAC signing key (minimum 32 characters) |
| `CORS_ALLOWED_ORIGINS` | Comma-separated client origins (defaults include `http://localhost:3000,http://localhost:5173`) |
| `GEMINI_API_KEY` | Optional Gemini API key to enable live AI responses in Guzo |
| `SUPABASE_URL`, `SUPABASE_SERVICE_KEY`, `SUPABASE_STORAGE_BUCKET` | Optional Supabase Storage config for admin image uploads |

### 2. Run the Backend API

Flyway automatically runs schema migrations and seeds catalog data and demo accounts on startup:

```bash
cd backend
./mvnw.cmd -pl controller spring-boot:run   # Windows
./mvnw -pl controller spring-boot:run       # macOS / Linux
```

Run the backend unit, integration, and architecture test suite (uses in-memory H2):

```bash
cd backend
./mvnw.cmd test   # Windows
./mvnw test       # macOS / Linux
```

Useful local backend endpoints (`dev` profile):
- **Health Check:** `http://localhost:8080/api/v1/health`
- **Actuator Health:** `http://localhost:8080/actuator/health`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI Spec:** `http://localhost:8080/v3/api-docs`

### 3. Run the Frontend SPA

The Vite dev server runs on port `5173` and proxies `/api` requests to `http://localhost:8080`:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173` in your browser.

Additional frontend scripts (run inside `frontend/`):

```bash
npm run lint     # Run Oxlint static checks
npm run build    # Build production bundle into frontend/dist/
npm run preview  # Preview the production bundle locally
```

---

## Demo Accounts

Flyway migration `V8__seed_frontend_data_and_demo_users.sql` seeds the following accounts for testing:

| Role | Name | Email | Password | Access |
| :--- | :--- | :--- | :--- | :--- |
| Traveler (`VISITOR`) | Abebe Bikila Jr. | `traveler@ethiotour.demo` | `demo123` | Traveler Hub (`/account/*`) with seeded bookings & trip |
| Traveler (`VISITOR`) | Elena Vance | `elena@ethiotour.demo` | `demo123` | Additional seeded traveler account |
| Admin (`ADMIN`) | Selamawit Tadesse | `admin@ethiotour.demo` | `admin123` | Full access to Admin Console (`/admin/*`) |

---

## Docker, CI/CD & Deployment

- **Unified Full-Stack Docker Image ([Dockerfile](Dockerfile)):** Builds `frontend/dist` with Node 20, copies the static bundle into Spring Boot's `resources/static/`, and runs a single Java 21 runtime serving both the SPA and `/api/v1/*` on `$PORT` (`8080` default). Configured for Render in [render.yaml](render.yaml).
- **Split Containers:** Use [frontend/Dockerfile](frontend/Dockerfile) (Nginx reverse-proxying `/api/` to `BACKEND_URL`) and [backend/Dockerfile](backend/Dockerfile) when deploying frontend and backend services separately.
- **CI/CD ([.github/workflows/ci-cd.yml](.github/workflows/ci-cd.yml)):** Runs `backend-ci` (`./mvnw -B test` & package) and `frontend-ci` (`npm ci`, `npm run lint`, `npm test --if-present`, `npm run build`) on pushes and PRs to `main`/`develop`, with production deploy hooks on `main`.

---

## Further Documentation

- **Frontend Technical Documentation:** [frontenddoc.md](frontenddoc.md)
- **Backend API Documentation:** [backend/README.md](backend/README.md)
- **Frontend Quick Reference:** [frontend/README.md](frontend/README.md)
- **Software Engineering Project Report:** [DOCUMENTATION.md](DOCUMENTATION.md)
- **Database Schema & ER Diagram:** [schema.md](schema.md)
- **Contribution & Git Workflow:** [CONTRIBUTING.md](CONTRIBUTING.md)
