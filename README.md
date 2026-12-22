# EthioTour

Full-stack Ethiopian tourism discovery, trip planning, and booking platform.

## Features

- **Public Discovery**: Browse Ethiopian destinations, cultural experiences, events, food & culture, multi-day tour packages, and hotels/lodges, complete with reviews, photo galleries, and destination maps.
- **Traveler Workspace**: Save favorite places, build custom multi-day trip itineraries, and submit or track tour and hotel bookings.
- **AI Travel Guide**: Floating assistant powered by the backend Gemini integration.
- **Admin Console**: Manage destinations, tours, hotels, experiences, events, bookings, users, and site content.

## Tech Stack

- **Frontend (`./frontend`)**: React 19, Vite 8, React Router 7, Bootstrap 5, Lucide icons, Oxlint
- **Backend (`./backend`)**: Java 21, Spring Boot 4.2.0 (multi-module Maven: `domain`, `service`, `repository`, `controller`), Spring Security + JWT, Spring Data JPA, MySQL, Flyway, Springdoc OpenAPI

## Repository Structure

```text
EthioTour/
├── frontend/               # React + Vite web application (dev server on :5173)
├── backend/                # Multi-module Spring Boot REST API (default port :8080)
│   ├── domain/             # Core models, enums, value objects, domain exceptions
│   ├── service/            # Business logic and transaction boundaries
│   ├── repository/         # JPA entities, repositories, and Flyway SQL migrations
│   └── controller/         # REST controllers, DTOs, security, and Spring Boot entry point
├── CONTRIBUTING.md
├── schema.md               # Full database table schemas and relationship diagram
└── README.md
```

## Database Schema

19 tables managed by Flyway migrations `V1`–`V11` (MySQL; H2 in MySQL mode for tests). See [schema.md](schema.md) for every column, constraint, and index.

```text
Legend:
  ───<  One-to-many (enforced DB foreign key)
  ────  One-to-one  (enforced DB foreign key + UNIQUE)
  ┄┄┄<  Logical ref (no DB foreign key)

users (1)
 ├──< refresh_tokens (*)           [user_id -> users.id, ON DELETE CASCADE]
 ├──── visitor_profiles (0..1)     [user_id -> users.id, UNIQUE, ON DELETE CASCADE]
 ├──< favorites (*)                [visitor_id -> users.id, ON DELETE CASCADE]
 ├──< bookings (*)                 [user_id -> users.id, ON DELETE CASCADE]
 ├──< trips (*)                    [user_id -> users.id, ON DELETE CASCADE]
 │     └──< trip_items (*)         [trip_id -> trips.id, ON DELETE CASCADE]
 └──< reviews (*)                  [user_id -> users.id, ON DELETE CASCADE]

destinations (0..1)
 ├──< experiences (*)              [destination_id -> destinations.id, ON DELETE SET NULL]
 └┄┄< tour_itinerary_days (*)      [destination_id (logical, no DB FK)]

tour_packages (1)
 └──< tour_itinerary_days (*)      [tour_package_id -> tour_packages.id, ON DELETE CASCADE]

accommodations (1)
 └──< accommodation_rooms (*)      [accommodation_id -> accommodations.id, ON DELETE CASCADE]
       └┄┄< bookings (*)           [room_id (logical, no DB FK)]

Polymorphic references (no DB foreign keys):
  favorites.(content_type, content_id) ┄┄> destinations | experiences | tour_packages | accommodations
                                           (CHECK: DESTINATION, EXPERIENCE, TOUR_PACKAGE, ACCOMMODATION)
  trip_items.(content_type, item_id)   ┄┄> catalog item
  reviews.(content_type, content_id)   ┄┄> catalog item
  bookings.(booking_type, item_id)     ┄┄> tour_packages | accommodations

Standalone tables (no foreign keys):
  events_festivals, food_culture, regions, site_content, travel_guide_sections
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

- Database schema & ER diagram: [schema.md](schema.md)
- Backend architecture & configuration details: [backend/README.md](backend/README.md)
- Contribution guidelines: [CONTRIBUTING.md](CONTRIBUTING.md)
