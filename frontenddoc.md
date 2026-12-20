# EthioTour — Frontend Web Development Documentation

> **Document Scope:** Technical documentation for the **EthioTour Frontend** (`./frontend`), prepared as a Web Development course submission. All architecture notes, routes, components, state flows, styling rules, build metrics, and configuration details are derived directly from the repository source code.

---

## Course Submission Information

| Field | Details |
| :--- | :--- |
| **Project Title** | **EthioTour** — Ethiopian Tourism Discovery, Trip Planning & Simulated Booking Platform |
| **Module Covered** | Frontend Web Application (`./frontend`) |
| **Course** | Web Development `[Confirm exact course code/title]` |
| **Prepared By** | `[Add student name(s) & ID(s)]` |
| **Instructor** | `[Add instructor name]` |
| **Submission Date** | `[Confirm submission date]` |

---

## Table of Contents

- [1. Executive Summary](#1-executive-summary)
- [2. Technology Stack & Dependencies](#2-technology-stack--dependencies)
- [3. Project Structure & Architecture](#3-project-structure--architecture)
- [4. Routing, Layouts & Access Control](#4-routing-layouts--access-control)
- [5. Global State Management](#5-global-state-management)
- [6. API Client, Data Mapping & Utilities](#6-api-client-data-mapping--utilities)
- [7. Core Features & Page Modules](#7-core-features--page-modules)
  - [7.1 Public Discovery Pages](#71-public-discovery-pages)
  - [7.2 Authentication & Profile Shell](#72-authentication--profile-shell)
  - [7.3 Traveler Workspace & Simulated Bookings](#73-traveler-workspace--simulated-bookings)
  - [7.4 Guzo AI Travel Guide & Safe Markdown](#74-guzo-ai-travel-guide--safe-markdown)
  - [7.5 Admin Management Console](#75-admin-management-console)
- [8. Styling, Responsive Design & Accessibility](#8-styling-responsive-design--accessibility)
- [9. Build, Linting & Deployment Configuration](#9-build-linting--deployment-configuration)
- [10. Verification Results & Technical Observations](#10-verification-results--technical-observations)

---

## 1. Executive Summary

The **EthioTour Frontend** is a Single-Page Application (SPA) built with **React 19**, **Vite 8**, **React Router 7**, **Bootstrap 5**, **Leaflet**, and **Lucide React**. It provides the user-facing web interface for exploring Ethiopian tourism resources—destinations, cultural and nature experiences, seasonal events/festivals, food and culture highlights, multi-day tour packages, and hotels/lodges—while supporting authenticated traveler planning and administrative content management.

Key client-side capabilities include:
- **Public Discovery & Search:** Interactive showcase hero, category/region/budget filters, detail pages with photo galleries, traveler reviews, and interactive Leaflet maps.
- **Traveler Workspace:** JWT-authenticated account hub for managing favorites, building day-by-day multi-stop trip itineraries (with print support), submitting simulated tour/hotel bookings, and updating profile preferences (including `ETB`/`USD` currency display).
- **AI Travel Companion (Guzo):** Persistent floating chat widget backed by `/api/v1/travel-guide/ask`, featuring prompt chips, conversation history in `localStorage`, simulated word-by-word streaming, and an XSS-safe custom Markdown renderer.
- **Admin Console:** Role-protected management interface for CRUD operations, publish visibility toggles, image/gallery uploads, booking status approvals, user status/history inspection, and homepage curation.

---

## 2. Technology Stack & Dependencies

Defined in [package.json](file:///c:/Users/HP/Downloads/EthioTour/frontend/package.json) and [index.html](file:///c:/Users/HP/Downloads/EthioTour/frontend/index.html):

| Category | Package / Resource | Version / Source | Purpose in Frontend |
| :--- | :--- | :--- | :--- |
| **UI Library** | `react`, `react-dom` | `^19.3.1` | Component rendering, hooks, and React 19 `StrictMode` root |
| **Routing** | `react-router-dom` | `^7.18.8` | Client-side routing, nested layouts, URL params, query params |
| **CSS Framework** | `bootstrap` | `^5.3.9` | Responsive 12-column grid, forms, tables, modals, utility classes |
| **Maps** | `leaflet` | `^1.9.4` | Interactive OpenStreetMap destination map and custom photo pins |
| **Icons** | `lucide-react` | `^1.94.0` | Crisp SVG UI icons across navigation, cards, forms, and dashboards |
| **Typography** | Google Fonts (`Inter`, `Outfit`) | Loaded in `index.html` | `Outfit` for display headings; `Inter` for body copy |
| **Build Tool** | `vite`, `@vitejs/plugin-react` | `^8.4.3`, `^6.3.1` | Fast HMR dev server, API proxy, and production bundle generation |
| **Linter** | `oxlint` | `^1.97.0` | Fast static analysis configured via `.oxlintrc.json` |

### NPM Scripts

| Script | Command | Description |
| :--- | :--- | :--- |
| `dev` | `vite` | Starts local dev server (default `http://localhost:5173`) with `/api` proxy to `:8080` |
| `build` | `vite build` | Bundles production assets into `frontend/dist/` |
| `lint` | `oxlint` | Runs Oxlint checks with `react` and `oxc` plugins |
| `preview` | `vite preview` | Serves the built `dist/` bundle locally for verification |

---

## 3. Project Structure & Architecture

The frontend application contains **54 source files** under `frontend/src/` alongside build, lint, and container configuration files in `frontend/`.

```text
frontend/
├── .oxlintrc.json              # Oxlint rules (react/rules-of-hooks, react/only-export-components)
├── Dockerfile                  # Multi-stage Node 20 build + Nginx 1.27 Alpine runtime
├── index.html                  # HTML5 entry, Google Fonts (Inter & Outfit), #root mount
├── nginx.conf.template         # Reverse proxy for /api/ and SPA fallback (try_files)
├── package.json                # Dependencies and npm scripts
├── vite.config.js              # Vite React plugin + /api dev proxy to localhost:8080
├── public/
│   └── favicon.svg             # Application favicon
└── src/
    ├── main.jsx                # Bootstrap CSS + theme.css import and ReactDOM root render
    ├── App.jsx                 # AuthProvider, AppDataProvider, BrowserRouter, route tree
    ├── styles/
    │   └── theme.css           # Design tokens, glassmorphism navbar, 3D arc, map & chat styles
    ├── context/
    │   ├── AuthContext.jsx     # Session hydration, auth actions, favorites, and trip state
    │   └── AppDataContext.jsx  # Catalog data, detail fetchers, bookings, and admin CRUD
    ├── services/
    │   ├── api.js              # Fetch wrapper, token refresh queue, transient retries, uploads
    │   ├── mappers.js          # DTO-to-UI normalization, Supabase image resolver, ETB/USD helper
    │   ├── markdown.js         # Lightweight XSS-safe Markdown block & inline tokenizer
    │   └── storage.js          # Safe localStorage wrapper for JWT tokens
    ├── layouts/
    │   ├── PublicLayout.jsx    # Floating Navbar, backend alert banner, Footer, MobileNav, Chat
    │   ├── AuthSplitLayout.jsx # Full-bleed crossfading auth shell for /login and /signup
    │   ├── DashboardShell.jsx  # Shared sticky sidebar, topbar, and UserProfileModal
    │   ├── AccountLayout.jsx   # Traveler Hub shell + FloatingGuideChat
    │   └── AdminLayout.jsx     # Admin Console shell
    ├── components/
    │   ├── booking/
    │   │   └── BookingWidgets.jsx   # Multi-step TourBookingWidget & HotelBookingWidget
    │   ├── cards/
    │   │   └── EntityCards.jsx      # DestinationCard, ExperienceCard, TourCard, HotelCard
    │   └── common/
    │       ├── ChatMarkdown.jsx     # Renders tokenized Markdown blocks for Guzo AI
    │       ├── CommonUI.jsx         # StatusBadge, EmptyState, SearchActionBar, FilterPills, modals, upload fields
    │       ├── DestinationMap.jsx   # Leaflet map with photo pin + Nominatim geocoding fallback
    │       ├── FloatingGuideChat.jsx# Floating Guzo AI assistant widget
    │       ├── Footer.jsx           # Site footer with Explore / Plan & Stay links
    │       ├── MobileNav.jsx        # Fixed mobile bottom navigation bar (< md)
    │       ├── Navbar.jsx           # Floating frosted glassmorphism header + mobile drawer
    │       ├── ReviewsSection.jsx   # 5-star review form, hover state, and review list
    │       └── RouteGuards.jsx      # RequireAuth, RequireVisitor, RequireAdmin guards
    └── pages/
        ├── auth/                    # LoginPage, SignupPage
        ├── public/                  # HomePage, listing pages, and detail pages (13 files)
        ├── account/                 # ProfilePage, BookingsPage, FavoritesPage, TripsPage, BookingCheckoutPage
        └── admin/                   # AdminOverviewPage + 8 management pages (9 files)
```

### Architectural Pattern

```text
+-------------------------------------------------------------------+
|                        Pages & Components                         |
|   (Public Pages, Traveler Hub, Auth Views, Admin Console, Modals) |
+---------------------------------+---------------------------------+
                                  | consumes hooks (useAuth / useAppData)
+---------------------------------v---------------------------------+
|                       React Context Layer                         |
|        AuthContext.jsx          |        AppDataContext.jsx       |
+---------------------------------+---------------------------------+
                                  | delegates HTTP & normalization
+---------------------------------v---------------------------------+
|                         Services Layer                            |
|   api.js (fetch, JWT refresh)   |  mappers.js / storage.js / md   |
+---------------------------------+---------------------------------+
                                  | JSON / Multipart REST over HTTP
                                  v
                    Spring Boot Backend (/api/v1/*)
```

---

## 4. Routing, Layouts & Access Control

Client-side routing is defined in [App.jsx](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/App.jsx) inside `BrowserRouter`. A helper component `ScrollToTop` listens to `useLocation().pathname` and resets `window.scrollTo(0, 0)` on every route transition.

### Route Guards ([RouteGuards.jsx](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/components/common/RouteGuards.jsx))

Each guard waits for `authReady` before deciding access (showing a centered Bootstrap spinner while session hydration completes):
- **`RequireAuth`**: Redirects unauthenticated visitors to `/login?redirect=<current-pathname>`. Used for booking checkout pages.
- **`RequireVisitor`**: Requires an authenticated user and redirects `admin` users to `/admin` so traveler-only workspace routes stay separated.
- **`RequireAdmin`**: Requires an authenticated user with `role === 'admin'`; non-admin authenticated users are redirected to `/`.

### Complete Route Table

| Route Path | Page Component | Layout | Guard | Access |
| :--- | :--- | :--- | :--- | :--- |
| `/login` | `LoginPage` | `AuthSplitLayout` | None | Public |
| `/signup` | `SignupPage` | `AuthSplitLayout` | None | Public |
| `/` | `HomePage` | `PublicLayout` | None | Public |
| `/destinations`, `/destinations/:id` | `DestinationsPage`, `DestinationDetailPage` | `PublicLayout` | None | Public |
| `/experiences`, `/experiences/:id` | `ExperiencesPage`, `ExperienceDetailPage` | `PublicLayout` | None | Public |
| `/tours`, `/tours/:id` | `ToursPage`, `TourDetailPage` | `PublicLayout` | None | Public |
| `/hotels`, `/hotels/:id` | `HotelsPage`, `HotelDetailPage` | `PublicLayout` | None | Public |
| `/events`, `/events/:id` | `EventsPage`, `EventDetailPage` | `PublicLayout` | None | Public |
| `/food-culture`, `/food-culture/:id` | `FoodCulturePage`, `FoodCultureDetailPage` | `PublicLayout` | None | Public |
| `/book/tour/:id` | `BookingCheckoutPage` (`mode="tour"`) | `PublicLayout` | `RequireAuth` | Signed-in users |
| `/book/hotel/:id` | `BookingCheckoutPage` (`mode="hotel"`) | `PublicLayout` | `RequireAuth` | Signed-in users |
| `/account/profile` | `ProfilePage` | `AccountLayout` | `RequireVisitor` | Visitor |
| `/account/bookings` | `BookingsPage` | `AccountLayout` | `RequireVisitor` | Visitor |
| `/account/favorites` | `FavoritesPage` | `AccountLayout` | `RequireVisitor` | Visitor |
| `/account/trips` | `TripsPage` | `AccountLayout` | `RequireVisitor` | Visitor |
| `/admin` | `AdminOverviewPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/destinations` | `AdminDestinationsPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/tours` | `AdminToursPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/hotels` | `AdminHotelsPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/experiences` | `AdminExperiencesPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/events` | `AdminEventsPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/bookings` | `AdminBookingsPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/users` | `AdminUsersPage` | `AdminLayout` | `RequireAdmin` | Admin |
| `/admin/content` | `AdminContentPage` | `AdminLayout` | `RequireAdmin` | Admin |

### Layout Shells

1. **`PublicLayout.jsx`**: Renders the fixed floating `Navbar`, an optional warning alert with a **Retry** button if the backend catalog fails to load, the active route `<Outlet />` (with `84px` top padding except on `/` and `/destinations/:id` which use full-bleed hero headers), `Footer`, `MobileNav`, and `FloatingGuideChat`.
2. **`AuthSplitLayout.jsx`**: Full-viewport background with crossfading Ethiopian photography (`simien-mountains.jpg` on `/login`, `lalibela-churches.jpg` on `/signup`), dark gradient scrim, brand header, and a frosted card container.
3. **`DashboardShell.jsx`**: Reusable shell powering both `AccountLayout` ("Traveler Hub") and `AdminLayout` ("Admin Console"). Includes a sticky `256px` desktop sidebar, mobile slide-over drawer, sticky topbar with account pill button, and the tabbed **`UserProfileModal`** (Profile summary, Settings for profile + travel preferences + account deactivation, and Change Password).

---

## 5. Global State Management

State is split across two React Context providers wrapping the application in [App.jsx](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/App.jsx):

### `AuthContext` ([AuthContext.jsx](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/context/AuthContext.jsx))
Manages authentication state and user-scoped planning data:
- **State:** `currentUser`, `authReady`, `userFavorites` (`{ destinations, experiences, tours, hotels }`), and `userTrips`.
- **Session Bootstrapping:** On mount, reads tokens from `localStorage` (`ethiotour_auth_tokens`). If an `accessToken` exists, calls `hydrateUserSession()` using `retryOnTransient` to fetch `/api/v1/auth/me`, `/api/v1/profile`, `/api/v1/favorites` (paginated), and `/api/v1/trips` in parallel. Non-transient failures clear stored tokens; transient backend startup failures (`502`/`503`/`504` or network errors) are retried without wiping tokens.
- **Auth Failure Hook:** Registers a callback via `setAuthFailureHandler` in `api.js` so failed token refreshes immediately reset React session state.
- **Exposed Actions:** `signIn`, `signUp`, `signOut`, `updateProfile`, `updatePreferences`, `changePassword`, `deactivateAccount`, `isFavorite`, `toggleFavorite`, `createTrip`, `updateTrip`, `deleteTrip`, `addItemToTrip`, and `removeItemFromTrip`.

### `AppDataContext` ([AppDataContext.jsx](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/context/AppDataContext.jsx))
Manages catalog data, bookings, site content, and admin mutations:
- **State:** `regions`, `destinations`, `hotels`, `experiences`, `tours`, `events`, `foodCulture`, `bookings`, `siteContent`, `loading`, and `error`.
- **Initial Load:** Fetches all public catalog collections in parallel (`Promise.all`) via `fetchAllPages` and `api.get`, wrapped in `retryOnTransient`.
- **Role-Aware Reloading:** Once `authReady` becomes `true`, refreshes `/api/v1/bookings` (or `/api/v1/admin/bookings` for admins). If `currentUser.role === 'admin'`, reloads catalog endpoints using `/api/v1/admin/*` routes so unpublished draft items are visible in admin tables.
- **On-Demand Detail Fetchers:** `fetchDestinationDetail`, `fetchTourDetail`, `fetchHotelDetail`, `fetchExperienceDetail`, `fetchEventDetail`, and `fetchFoodCultureDetail` merge fresh server records into context state (supporting both UUIDs and slugs in URLs).
- **Booking & Admin CRUD:** `createBooking`, `cancelBooking`, `updateBookingStatus`, `updateSiteContent`, and save/publish/delete methods for destinations, tours, hotels, experiences, and events.

---

## 6. API Client, Data Mapping & Utilities

### HTTP Client ([api.js](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/services/api.js))
- **Base URL:** Reads `import.meta.env.VITE_API_BASE_URL` (defaults to empty string for relative `/api/*` requests routed through Vite's dev proxy or Nginx in production).
- **Envelope Unwrapping & Errors:** Parses JSON safely and checks `!res.ok || payload.success === false`, throwing a structured `ApiError(message, status, errorCode, fieldErrors)` that surfaces field-level validation errors.
- **Automatic JWT Refresh:** Intercepts `401` responses when `auth` and `retry` are enabled and a `refreshToken` exists. Uses a shared `refreshPromise` singleton so concurrent unauthorized requests trigger only one `POST /api/v1/auth/refresh` call before replaying the original request with the new access token.
- **Transient Retry:** `retryOnTransient` retries network failures or `502`/`503`/`504` responses with staggered backoff delays (`1.5s`, `3s`, `5s`, `5s`, `5s`), respecting cancellation flags.
- **Pagination & Uploads:** `fetchAllPages` iterates `page=0..N` until `data.last` is `true` or an empty page is returned. `api.uploadImage(file)` submits `FormData` to `POST /api/v1/admin/uploads/images`.

### Domain Mappers & Media Resolution ([mappers.js](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/services/mappers.js))
- **DTO Normalization:** `mapDestination`, `mapExperience`, `mapTour`, `mapHotel`, `mapBooking`, `mapUser`, `mapEvent`, `mapFoodCulture`, and `mapTrip` translate backend fields into consistent frontend shapes (e.g., mapping backend `unesco`/`featured`/`published` flags to `isUnesco`/`isFeatured`/`isPublished`, normalizing enums to lowercase where expected, and generating `regionId` slugs).
- **Image URL Resolution (`resolveImageUrl`):** Preserves full `http(s)://` URLs, rewrites relative `/images/*` or `/uploads/images/*` paths to the public Supabase Storage bucket (`VITE_SUPABASE_STORAGE_URL`, defaulting to `https://qyypbqgiuzhteofjmebv.supabase.co/storage/v1/object/public/ethiotour-images`), and falls back to keyword-matched images (`KEYWORD_IMAGES`) if no URL is provided.
- **Currency Formatting (`formatMoney`):** Formats ETB amounts or converts ETB to USD using `USD_TO_ETB_RATE = 125`.

### Token Persistence ([storage.js](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/services/storage.js))
- Reads, writes, and clears `{ accessToken, refreshToken }` under `ethiotour_auth_tokens` in `localStorage` inside `try/catch` guards to handle restricted browser storage environments gracefully.

---

## 7. Core Features & Page Modules

### 7.1 Public Discovery Pages

| Page / Component | Key Functionality |
| :--- | :--- |
| **`HomePage.jsx`** | Full-screen Ken Burns rotating hero reel (`motion-0`..`motion-3`, `4200ms` interval, play/pause toggle), 3D perspective rotating landmark arc (`getArcDiff`), hero search redirecting to `/destinations?q=...`, 6-tile Bento grid (`et-bento-grid`), curated Experiences/Tours/Hotels sections, and configurable promotional banner that dispatches `ethiotour:open-guide-chat` to open Guzo AI. |
| **`DestinationsPage.jsx`** | Live search across name, summary, history, and region; region dropdown; UNESCO-only toggle button; dynamic category `FilterPills`; reset filters control. |
| **`DestinationDetailPage.jsx`** | Full-bleed cover hero with gradient dissolve, quick-action buttons, and a 7-tab interface (`Overview`, `Culture`, `Info`/Safety, `Hotels`, `Tours`, `Photos` with modal lightbox, and `Map`). Includes `ReviewsSection`, `AddToTripModal`, favorite toggle, and "More in Region" cards. |
| **`DestinationMap.jsx`** | Initializes a `Leaflet` map (`L.map`) with OpenStreetMap tiles, zoom controls, disabled scroll-wheel zoom, and a circular destination photo marker (`L.divIcon`). Uses a lookup table (`DESTINATION_COORDS`) with region fallbacks and live OpenStreetMap Nominatim geocoding for unlisted slugs, plus external links to OpenStreetMap and Google Maps Directions. |
| **`ExperiencesPage.jsx` & `ExperienceDetailPage.jsx`** | Category filter pills and keyword search; detail view with duration, best time, practical info, parent destination link, trip/favorite actions, and `ReviewsSection`. |
| **`ToursPage.jsx` & `TourDetailPage.jsx`** | Duration-range filter (`2–3 Days`, `4–5 Days`, `6+ Days`) and destination-aware keyword search; detail view with covered destination mini-cards, day-by-day itinerary timeline, inclusions/exclusions lists, `ReviewsSection`, and sticky `TourBookingWidget`. |
| **`HotelsPage.jsx` & `HotelDetailPage.jsx`** | Region and max nightly price filters (`5,000`–`25,000 ETB`); detail view with dual photo gallery, amenities grid, interactive room-tier selector (`selectedRoomId`), `ReviewsSection`, and sticky `HotelBookingWidget`. |
| **`EventsPage.jsx` & `EventDetailPage.jsx`** | Month filter pills, region filter, and search for Ethiopian seasonal festivals and cultural gatherings. |
| **`FoodCulturePage.jsx` & `FoodCultureDetailPage.jsx`** | Category filter pills and search for Ethiopian cuisine, coffee rituals, and regional traditions. |

### 7.2 Authentication & Profile Shell

- **`LoginPage.jsx`**: Email/password form with password visibility toggle, supports `?redirect=...` query parameter, and routes `admin` users to `/admin` and visitors to `/account/profile`.
- **`SignupPage.jsx`**: Registration form validating passwords client-side with `^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,100}$` before invoking `signUp` (which registers via `/api/v1/auth/register` and immediately signs the user in).
- **`DashboardShell.jsx` (`UserProfileModal`)**: Accessible from the top-right user pill in both traveler and admin dashboards. Provides profile display, editing of display name/phone/country/bio, visitor travel preferences (`preferredCurrency`, `travelStyle`, `travelInterests`), password updates, and account deactivation.

### 7.3 Traveler Workspace & Simulated Bookings

- **`BookingWidgets.jsx` (`TourBookingWidget` & `HotelBookingWidget`)**:
  - Three-step workflow: `form` -> `review` -> `confirmed` (displays generated `referenceCode`).
  - `TourBookingWidget` includes a live `ETB`/`USD` currency toggle, traveler count (`1–15`), travel date, and optional notes.
  - `HotelBookingWidget` validates `checkOut > checkIn`, computes night count dynamically, and syncs room selection with `HotelDetailPage` or `BookingCheckoutPage`.
  - Unauthenticated users attempting to review a booking are redirected to `/login?redirect=...`.
- **`ProfilePage.jsx`**: Displays KPI cards (Bookings, Confirmed, Saved Items, Trip Plans/Stops), quick planning shortcuts, recent bookings table formatted in the user's `preferredCurrency`, active trip summaries, and destination recommendations scored against `currentUser.travelInterests`.
- **`BookingsPage.jsx`**: Filterable list (`All`, `Tours`, `Hotels`) with status badges and cancellation action for `pending`/`confirmed` bookings.
- **`FavoritesPage.jsx`**: Segmented tab view (`Destinations`, `Experiences`, `Tours`, `Hotels`) rendering saved cards.
- **`TripsPage.jsx`**: Full trip itinerary builder allowing users to create/edit/delete trips, add non-duplicate published stops (`Destination`, `Hotel`, `Tour`, `Experience`) assigned to specific day numbers, view stops grouped by day, remove stops, and print itineraries via `window.print()`.

### 7.4 Guzo AI Travel Guide & Safe Markdown

- **`FloatingGuideChat.jsx`**:
  - Renders a circular floating action button (`et-guide-fab`) and expandable chat panel (`et-guide-floating-panel`) in `PublicLayout` and `AccountLayout`.
  - Persists up to `50` messages in `localStorage` (`ethiotour_guide_chat_history`) and forwards up to `12` recent conversation turns to `POST /api/v1/travel-guide/ask`.
  - Animates avatar states (`thinking` wobble, `speaking` pulse ring), streams responses word-by-word (`24ms` interval) with a **Stop** button to flush immediately, provides 6 preset `PROMPT_CHIPS`, and supports clearing chat history.
- **`markdown.js` & `ChatMarkdown.jsx`**:
  - Custom block parser (`parseMarkdownBlocks`) supporting headings (`#`–`####`), unordered/ordered lists (including 2-space nested items), horizontal rules, and paragraphs.
  - Inline tokenizer (`tokenizeInline`) supporting `**bold**`, `*italic*`, `` `code` ``, and `[label](href)` links.
  - **XSS Protection:** Parses into React elements instead of `dangerouslySetInnerHTML`, and validates link targets with `SAFE_URL_RE = /^(https?:\/\/|\/)/i`—blocking `javascript:` or unsafe protocols by falling back to plain text. Internal `/` links render via React Router `<Link>`; external links add `target="_blank" rel="noopener noreferrer"`.

### 7.5 Admin Management Console

| Admin Page | Route | Capabilities |
| :--- | :--- | :--- |
| **`AdminOverviewPage.jsx`** | `/admin` | Fetches `/api/v1/admin/overview` for 6 KPI cards (Destinations, Active Tours, Hotels, Registered Users, Pending & Confirmed Bookings), shortcuts, and recent bookings table. |
| **`AdminDestinationsPage.jsx`** | `/admin/destinations` | Search & region filter, publish/hide toggle (`PATCH .../publish`), delete, and modal editor with category toggles, `ImageUploadField`, `GalleryUploadField`, UNESCO/published checkboxes. |
| **`AdminToursPage.jsx`** | `/admin/tours` | Create/edit/delete tour packages, toggle visibility, select covered destinations, edit multi-day itinerary rows, inclusions/exclusions, and upload cover image. |
| **`AdminHotelsPage.jsx`** | `/admin/hotels` | Search, publish/hide toggle, edit accommodation type/price tier/amenities, upload cover & gallery photos, and add/edit room tiers (rate, capacity, available units). |
| **`AdminExperiencesPage.jsx`** | `/admin/experiences` | Create, edit, and delete experiences linked to regions and destinations with image upload. |
| **`AdminEventsPage.jsx`** | `/admin/events` | Create, edit, and delete seasonal festivals/events with month, date, region, and image upload. |
| **`AdminBookingsPage.jsx`** | `/admin/bookings` | Filter by reference/customer/type/status; inspect booking modal; approve (`confirmed`), reject, complete, or cancel bookings. |
| **`AdminUsersPage.jsx`** | `/admin/users` | Lists paginated users (`/api/v1/admin/users`), inspects per-user booking history modal, and toggles `ACTIVE` / `DEACTIVATED` status for non-admin accounts. |
| **`AdminContentPage.jsx`** | `/admin/content` | Configures homepage hero headline/subtitle/image, promotional banner toggle & copy, and curated featured IDs (max 6 destinations, 3 tours, 3 experiences, 4 hotels). |

---

## 8. Styling, Responsive Design & Accessibility

### Design System ([theme.css](file:///c:/Users/HP/Downloads/EthioTour/frontend/src/styles/theme.css))
- **Color Palette:** Pure white surfaces (`#ffffff`) and subtle gray panels (`#f7f7f9`) paired with deep ink (`#111113`), muted slate (`#64666e`), Ethiopian forest green primary accent (`--et-accent: #174D3A`, hover `#10382A`, soft `#EAF4F0`), and gold highlight (`--et-gold: #f5a623`).
- **Typography:** Display headings (`h1`–`h6`, `.font-display`) use `Outfit` with `-0.015em` letter-spacing; body text uses `Inter`.
- **Custom Components:** Frosted glassmorphism fixed navbar (`backdrop-filter: blur(18px) saturate(160%)`), editorial cards with `4 / 3` media aspect ratio and hover image zoom, segmented pill tab tracks (`.et-tab-track`), 3D perspective hero arc (`perspective: 1100px`), and animated chat bubbles.

### Responsive Breakpoints & Mobile UX
- Uses Bootstrap 5 responsive grids (`col-12 col-sm-6 col-lg-4`, etc.) and custom `@media` rules (`991.98px`, `767.98px`, `575.98px`).
- On screens `< lg` (`992px`), desktop navigation collapses into a toggleable frosted mobile drawer (`et-mobile-drawer`) and dashboard sidebars switch to an off-canvas overlay.
- On screens `< md` (`768px`), `MobileNav.jsx` provides a fixed bottom navigation bar (`Home`, `Places`, `Tours`, `Hotels`, `Account`/`Admin`), while `FloatingGuideChat` repositions above the bottom bar (`bottom: 76px`).

### Accessibility Practices Observed
- Semantic landmarks (`<header>`, `<main>`, `<nav aria-label="...">`, `<footer>`).
- Keyboard-accessible buttons and descriptive `aria-label` attributes on icon-only controls (favorite hearts, close buttons, password visibility toggles, mobile menu, star rating buttons with `role="radiogroup"` and `aria-pressed`).
- `@media (prefers-reduced-motion: reduce)` rule in `theme.css` sets transitions and animations to `0.01ms` for motion-sensitive users.

---

## 9. Build, Linting & Deployment Configuration

### Development Proxy ([vite.config.js](file:///c:/Users/HP/Downloads/EthioTour/frontend/vite.config.js))
During local development (`npm run dev`), Vite proxies `/api` requests to `http://localhost:8080` (`changeOrigin: true`), eliminating CORS issues when running the Spring Boot backend locally.

### Linting ([.oxlintrc.json](file:///c:/Users/HP/Downloads/EthioTour/frontend/.oxlintrc.json))
Configured with `react` and `oxc` plugins:
- `"react/rules-of-hooks": "error"`
- `"react/only-export-components": ["warn", { "allowConstantExport": true }]`

### Containerization & CI/CD
1. **Standalone Frontend Container ([frontend/Dockerfile](file:///c:/Users/HP/Downloads/EthioTour/frontend/Dockerfile) & [nginx.conf.template](file:///c:/Users/HP/Downloads/EthioTour/frontend/nginx.conf.template)):**
   - Stage 1 (`node:20-alpine`): Runs `npm ci` and `npm run build`.
   - Stage 2 (`nginx:1.27-alpine`): Serves `/usr/share/nginx/html`, configures `client_max_body_size 6m` (matching 5 MB image uploads), proxies `/api/` to `${BACKEND_URL}`, and falls back all SPA routes to `/index.html`.
2. **Unified Full-Stack Container ([Dockerfile](file:///c:/Users/HP/Downloads/EthioTour/Dockerfile)):**
   - Builds `frontend/dist` with Node 20 and copies the static bundle into `backend/controller/src/main/resources/static/` so Spring Boot serves both the SPA and REST API from a single JAR.
3. **GitHub Actions CI/CD ([ci-cd.yml](file:///c:/Users/HP/Downloads/EthioTour/.github/workflows/ci-cd.yml)):**
   - The `frontend-ci` job runs on Node 20 for pushes/PRs to `main` and `develop`: `npm ci` -> `npm run lint` -> `npm test --if-present` -> `npm run build`, and uploads `frontend/dist` as a workflow artifact.

---

## 10. Verification Results & Technical Observations

### Local Lint & Build Verification
Executed in `frontend/` against the current codebase:

- **Linter (`npm run lint` / `oxlint`):**
  - Result: **Exited with code 0** (`0` errors, `15` warnings across `54` files with `104` rules in `254ms`).
  - Warnings observed: `react(set-state-in-effect)` in detail/context/dashboard `useEffect` hooks (e.g., resetting loading state or syncing form state) and `react(only-export-components)` for exporting `useAuth` / `useAppData` alongside providers.
- **Production Build (`npm run build` / `vite v8.4.4`):**
  - Result: **Succeeded in 1.42s** (`2290` modules transformed).
  - Generated artifacts:
    - `dist/index.html` — `0.82 kB` (gzip `0.45 kB`)
    - `dist/assets/index-sElHU_Dq.css` — `265.56 kB` (gzip `41.77 kB`)
    - `dist/assets/index-CuHAEI_K.js` — `666.81 kB` (gzip `179.41 kB`)

### Technical Observations & Potential Improvements
1. **No Automated Frontend Test Suite:** `package.json` does not currently include a `test` script (Vitest / React Testing Library / Playwright), so `.github/workflows/ci-cd.yml` runs `npm test --if-present` as a no-op.
2. **Bundle Size Warning:** Vite reports `index-*.js` (`666.81 kB`) exceeds the default `500 kB` chunk threshold because all public, account, and admin pages (plus Leaflet) are bundled eagerly. Adding `React.lazy()` / `Suspense` route-level code splitting for `/admin/*` and `/account/*` would reduce initial load size.
3. **Client-Side Filtering:** `AppDataContext` loads all paginated catalog items into memory at startup (`fetchAllPages`) and filters them client-side on listing pages, which works cleanly for the current dataset size but would benefit from server-side query parameters if catalog volume grows significantly.
4. **Static Image & Proxy Dependency:** Local dev requires the backend on `:8080` for `/api/*` requests, while `mappers.js` defaults relative `/images/*` and `/uploads/images/*` paths to the configured Supabase Storage bucket URL (`VITE_SUPABASE_STORAGE_URL`).
