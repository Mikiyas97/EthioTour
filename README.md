# EthioTour

[![EthioTour CI/CD Pipeline](https://github.com/Mikiyas97/EthioTour/actions/workflows/ci-cd.yml/badge.svg)](https://github.com/Mikiyas97/EthioTour/actions/workflows/ci-cd.yml)

Full-stack Ethiopian tourism discovery, trip planning, and booking platform.

## Project Links

- **GitHub Repository**: [https://github.com/Mikiyas97/EthioTour](https://github.com/Mikiyas97/EthioTour)
- **GitHub Actions CI/CD**: [EthioTour CI/CD Pipeline](https://github.com/Mikiyas97/EthioTour/actions/workflows/ci-cd.yml)
- **Jira Project Board**: [Ethio Tour and Discover — Backend (ETD)](https://mikiyashulualem.atlassian.net/jira/software/projects/ETD/boards/4)
- **Public Deployed URL**: *Pending deployment — update with live Vercel/Render URL once hosted*

## Problem Statement & Intended Users

### Problem Statement
Travelers planning trips across Ethiopia often rely on scattered blogs, outdated directories, and disconnected spreadsheets to discover destinations, compare tour packages, organize multi-day itineraries, and track trip budgets. Local tour operators and platform administrators also lack a unified system to curate regional offerings, moderate visitor feedback, and process tour/hotel inquiries.

### Intended Users
- **Travelers & Visitors (`VISITOR`)**: Domestic and international tourists exploring Ethiopian destinations, cultural events, food & heritage, and accommodations while building day-by-day itineraries, managing trip budgets (`USD`/`ETB`), saving favorites, submitting demo bookings, and chatting with the Guzo AI Travel Guide.
- **Platform Administrators (`ADMIN`)**: Tourism content curators and operations staff who manage catalog entries, moderate visitor reviews, oversee demo booking statuses, and monitor platform metrics.

## Team Members & Responsibilities

| Member | Role | Owned Modules & Jira Scope |
| --- | --- | --- |
| **Mikiyas Hulualem** | Backend Architect, Auth/RBAC & Admin Lead | Layered Maven architecture, JWT & refresh-token auth (`ETD-2`–`ETD-30`), visitor profile & preferences (`ETD-40`–`ETD-42`), trip budget schema & calculations (`ETD-48`, `ETD-50`), admin dashboard/visitor/booking management (`ETD-56`, `ETD-61`–`ETD-64`), CI/CD setup |
| **Sosina Hailu** | Catalog, Itinerary & Moderation Lead | Tourism catalog schema & 53-destination seed (`ETD-31`), public destinations & events APIs (`ETD-32`, `ETD-33`, `ETD-36`), admin catalog CRUD (`ETD-38`, `ETD-39`), itinerary & budget endpoints (`ETD-43`–`ETD-45`, `ETD-49`), reviews & moderation (`ETD-57`, `ETD-59`, `ETD-60`) |
| **Muluneh Babush** | Catalog Extensions, Favorites & Bookings Lead | Public experiences, packages & pricing estimates, food/culture & accommodations (`ETD-34`, `ETD-35`, `ETD-37`), itinerary day item assignment & moves (`ETD-46`, `ETD-47`), favorites (`ETD-51`, `ETD-52`), demo bookings (`ETD-53`–`ETD-55`), visitor reviews (`ETD-58`), integration & UI work (`ETD-67`–`ETD-70`) |

## Features

- **Public Discovery**: Browse Ethiopian destinations, cultural experiences, events, food & culture, multi-day tour packages, and hotels/lodges, complete with reviews, photo galleries, and destination maps.
- **Traveler Workspace**: Save favorite places, build custom multi-day trip itineraries, and submit or track tour and hotel bookings.
- **AI Travel Guide**: Floating assistant powered by the backend Gemini integration.
- **Admin Console**: Manage destinations, tours, hotels, experiences, events, bookings, users, and site content.

## Tech Stack

- **Frontend (`./frontend`)**: React 19, Vite 8, React Router 7, Bootstrap 5, Lucide icons, Oxlint
- **Backend (`./backend`)**: Java 21, Spring Boot 4.2.0 (multi-module Maven: `domain`, `service`, `repository`, `controller`), Spring Security + JWT, Spring Data JPA, MySQL, Flyway, Springdoc OpenAPI
- **CI/CD**: GitHub Actions ([`.github/workflows/ci-cd.yml`](.github/workflows/ci-cd.yml)) running backend tests/packaging, frontend lint/build, and `main` deployment hooks via GitHub Secrets

## Repository Structure

```text
EthioTour/
├── .github/
│   ├── workflows/ci-cd.yml # Automated CI/CD pipeline (backend, frontend, deploy)
│   └── pull_request_template.md
├── frontend/               # React + Vite web application (dev server on :5173)
├── backend/                # Multi-module Spring Boot REST API (default port :8080)
│   ├── domain/             # Core models, enums, value objects, domain exceptions
│   ├── service/            # Business logic and transaction boundaries
│   ├── repository/         # JPA entities, repositories, and Flyway SQL migrations
│   └── controller/         # REST controllers, DTOs, security, and Spring Boot entry point
├── CONTRIBUTING.md
└── README.md
```

## Demo Accounts

Flyway migration `V8__seed_frontend_data_and_demo_users.sql` seeds the following accounts for local testing:

| Role | Name | Email | Password | Notes |
| --- | --- | --- | --- | --- |
| Traveler (`VISITOR`) | Abebe Bikila Jr. | `traveler@ethiotour.demo` | `demo123` | Primary seeded traveler with sample bookings |
| Traveler (`VISITOR`) | Elena Vance | `elena@ethiotour.demo` | `demo123` | Additional seeded traveler account |
| Admin (`ADMIN`) | Selamawit Tadesse | `admin@ethiotour.demo` | `admin123` | Full access to `/admin` console |

## Quick Start

### 1. Backend (`./backend`)

Requires **Java 21+** and **MySQL** (for `dev`/`prod` profiles; tests run in-memory with H2).

1. Create `backend/.env` from the example and update `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` (32+ characters):

   ```bash
   cp backend/.env.example backend/.env
   ```

2. Run the API server (Flyway runs migrations and seeds demo data automatically on startup):

   ```bash
   cd backend
   ./mvnw.cmd -pl controller spring-boot:run   # Windows
   ./mvnw -pl controller spring-boot:run       # macOS/Linux
   ```

3. Run the backend test suite:

   ```bash
   cd backend
   ./mvnw.cmd test   # Windows
   ./mvnw test       # macOS/Linux
   ```

Useful backend URLs (when running on port `8080`):
- Health Check: `http://localhost:8080/api/v1/health`
- Swagger UI (`dev` profile): `http://localhost:8080/swagger-ui.html`
- OpenAPI Spec (`dev` profile): `http://localhost:8080/v3/api-docs`

### 2. Frontend (`./frontend`)

Requires **Node.js**. Vite proxies `/api`, `/uploads`, and `/images` requests to `http://localhost:8080`.

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

Lint and production build:

```bash
cd frontend
npm run lint
npm run build
```

## Further Documentation

- Backend architecture & configuration details: [backend/README.md](backend/README.md)
- Contribution guidelines: [CONTRIBUTING.md](CONTRIBUTING.md)
