# EthioTour — Software Engineering Project Report

> **Document Scope:** Comprehensive Software Engineering Project Documentation focused on the **EthioTour Backend System**, **DevOps / CI/CD Pipeline**, **Testing**, **Project Management (Jira & GitHub)**, and **Deployment Architecture**, including REST API integration context for the separately developed React frontend.

---

## Cover Page

| Field | Project Information |
| :--- | :--- |
| **Institution** | Debre Berhan University |
| **College** | College of Computing |
| **Department** | Department of Software Engineering |
| **Course** | Software Engineering Tools and Practices |
| **Assessment** | Group Mini-Project (20% of Course Grade) |
| **Project Title** | **EthioTour** — Ethiopian Tourism Discovery, Trip Planning, and Simulated Booking Platform |
| **Repository URL** | https://github.com/Mikiyas97/EthioTour |
| **GitHub Actions CI/CD** | https://github.com/Mikiyas97/EthioTour/actions/workflows/ci-cd.yml |
| **Jira Project URL** | https://mikiyashulualem.atlassian.net/jira/software/projects/ETD/boards/4 |
| **Deployed Backend URL** | `[TO BE VERIFIED: Insert Public Render / Hosting Backend URL]` |
| **Deployed Frontend URL** | `[TO BE VERIFIED: Insert Public Vercel / Netlify Frontend URL]` |
| **Instructor** | Adane B. (MSc.) |
| **Submission Date** | December 21, 2026 `[TO BE CONFIRMED BY TEAM]` |

### Group Members

| No. | Full Name | University ID | GitHub Handle(s) | Primary Role |
| :---: | :--- | :--- | :--- | :--- |
| 1 | **Mikiyas Hulualem** | `[TO BE VERIFIED: Student ID]` | `mikiyas97` / `Mikiyas` | Backend Lead, Architecture, Security/JWT, Admin APIs, CI/CD |
| 2 | **Sosina Hailu** | `[TO BE VERIFIED: Student ID]` | `sosihailu2112-oss` / `Sosina_H` | Database/Flyway, Tourism Catalog APIs, Itineraries, Reviews |
| 3 | **Muluneh Babush** | `[TO BE VERIFIED: Student ID]` | `muluneh819-dotcom` / `Muluneh` | Environment/Validation/CORS, Experiences/Tours, Favorites, Bookings, Integration Tests |

---

## Table of Contents

- [Cover Page](#cover-page)
- [Table of Contents](#table-of-contents)
- [Chapter 1: Introduction](#chapter-1-introduction)
  - [1.1 Background](#11-background)
  - [1.2 Problem Statement](#12-problem-statement)
  - [1.3 Proposed Solution](#13-proposed-solution)
  - [1.4 Objectives](#14-objectives)
  - [1.5 Project Scope](#15-project-scope)
  - [1.6 Target Users](#16-target-users)
  - [1.7 Significance of the Project](#17-significance-of-project)
- [Chapter 2: Project Overview](#chapter-2-project-overview)
  - [2.1 Project Description](#21-project-description)
  - [2.2 Main Backend Features](#22-main-backend-features)
  - [2.3 User Roles and Access Matrix](#23-user-roles-and-access-matrix)
  - [2.4 System Capabilities](#24-system-capabilities)
  - [2.5 Functional Requirements](#25-functional-requirements)
  - [2.6 Non-Functional Requirements](#26-non-functional-requirements)
  - [2.7 Project Limitations and Scope Evolution](#27-project-limitations-and-scope-evolution)
- [Chapter 3: System Analysis and Design](#chapter-3-system-analysis-and-design)
  - [3.1 System Architecture](#31-system-architecture)
  - [3.2 Use-Case Diagram](#32-use-case-diagram)
  - [3.3 Backend Multi-Module Architecture](#33-backend-multi-module-architecture)
  - [3.4 Database Architecture and ER Diagram](#34-database-architecture-and-er-diagram)
  - [3.5 API Design and Standardized Envelopes](#35-api-design-and-standardized-envelopes)
  - [3.6 Authentication, Authorization, and Request Workflow](#36-authentication-authorization-and-request-workflow)
  - [3.7 Component Communication (Frontend-to-Backend REST Contract)](#37-component-communication-frontend-to-backend-rest-contract)
- [Chapter 4: Technologies and Development Environment](#chapter-4-technologies-and-development-environment)
  - [4.1 Technology Stack Summary](#41-technology-stack-summary)
  - [4.2 Backend Installation Prerequisites](#42-backend-installation-prerequisites)
  - [4.3 Environment Configuration Variables](#43-environment-configuration-variables)
  - [4.4 Local Setup, Migration, and Execution Commands](#44-local-setup-migration-and-execution-commands)
- [Chapter 5: Project Management Using Jira](#chapter-5-project-management-using-jira)
  - [5.1 Jira Project Setup and Board Configuration](#51-jira-project-setup-and-board-configuration)
  - [5.2 Methodology, Tool Usage Workflow, and States](#52-methodology-tool-usage-workflow-and-states)
  - [5.3 Epics Overview](#53-epics-overview)
  - [5.4 Team Member Responsibilities and Complete Jira Task Traceability](#54-team-member-responsibilities-and-complete-jira-task-traceability)
  - [5.5 Jira vs. Repository Reconciliation Notes](#55-jira-vs-repository-reconciliation-notes)
  - [5.6 Jira Evidence Placeholders](#56-jira-evidence-placeholders)
- [Chapter 6: Git and GitHub Collaboration](#chapter-6-git-and-github-collaboration)
  - [6.1 Repository Organization and Collaboration Rules](#61-repository-organization-and-collaboration-rules)
  - [6.2 Branching Strategy](#62-branching-strategy)
  - [6.3 Commit Conventions](#63-commit-conventions)
  - [6.4 Pull Request Workflow, Code Reviews, and Merge Conflict Resolution](#64-pull-request-workflow-code-reviews-and-merge-conflict-resolution)
  - [6.5 Verifiable GitHub Activity and Individual Contributions](#65-verifiable-github-activity-and-individual-contributions)
  - [6.6 Git and GitHub Evidence Placeholders](#66-git-and-github-evidence-placeholders)
- [Chapter 7: System Implementation](#chapter-7-system-implementation)
  - [7.1 Module 1: Foundation, Standardized Envelopes, and Global Exception Handling](#71-module-1-foundation-standardized-envelopes-and-global-exception-handling)
  - [7.2 Module 2: Authentication, JWT Lifecycle, and Security Filtering](#72-module-2-authentication-jwt-lifecycle-and-security-filtering)
  - [7.3 Module 3: Visitor Profile and Preferences](#73-module-3-visitor-profile-and-preferences)
  - [7.4 Module 4: Public & Admin Tourism Catalog, Pricing, and Image Uploads](#74-module-4-public--admin-tourism-catalog-pricing-and-image-uploads)
  - [7.5 Module 5: Favorites and Trip Itinerary Management](#75-module-5-favorites-and-trip-itinerary-management)
  - [7.6 Module 6: Simulated Bookings and Room Availability Validation](#76-module-6-simulated-bookings-and-room-availability-validation)
  - [7.7 Module 7: Traveler Reviews and Moderation](#77-module-7-traveler-reviews-and-moderation)
  - [7.8 Module 8: Guzo AI Travel Guide (Gemini Integration)](#78-module-8-guzo-ai-travel-guide-gemini-integration)
  - [7.9 Module 9: Admin Dashboard KPIs and User Management](#79-module-9-admin-dashboard-kpis-and-user-management)
  - [7.10 Complete Verified REST API Endpoint Reference](#710-complete-verified-rest-api-endpoint-reference)
  - [7.11 Sample API Requests and Responses](#711-sample-api-requests-and-responses)
- [Chapter 8: Software Testing](#chapter-8-software-testing)
  - [8.1 Testing Objectives and Strategy](#81-testing-objectives-and-strategy)
  - [8.2 Automated Backend Test Architecture & How Tools Are Used](#82-automated-backend-test-architecture--how-tools-are-used)
  - [8.3 Verified Automated Test Execution Results](#83-verified-automated-test-execution-results)
  - [8.4 Detailed Test-Case Matrix](#84-detailed-test-case-matrix)
  - [8.5 Frontend Lint & Build Verification (CI Interface Check)](#85-frontend-lint--build-verification-ci-interface-check)
  - [8.6 Identified Bugs, Corrections, and Remaining Testing Needs](#86-identified-bugs-corrections-and-remaining-testing-needs)
  - [8.7 Testing Evidence Placeholders](#87-testing-evidence-placeholders)
- [Chapter 9: DevOps and CI/CD](#chapter-9-devops-and-cicd)
  - [9.1 CI/CD Concepts Applied and Pipeline Flow](#91-cicd-concepts-applied-and-pipeline-flow)
  - [9.2 GitHub Actions Workflow Configuration](#92-github-actions-workflow-configuration)
  - [9.3 Pipeline Jobs, Triggers, and Verification Steps](#93-pipeline-jobs-triggers-and-verification-steps)
  - [9.4 Environment Variables and GitHub Secrets (Step-by-Step Setup)](#94-environment-variables-and-github-secrets-step-by-step-setup)
  - [9.5 Failure Detection, Troubleshooting, and Current CI/CD Gaps](#95-failure-detection-troubleshooting-and-current-cicd-gaps)
  - [9.6 CI/CD Evidence Placeholders](#96-cicd-evidence-placeholders)
- [Chapter 10: Hosting and Deployment](#chapter-10-hosting-and-deployment)
  - [10.1 Deployment Architecture Overview](#101-deployment-architecture-overview)
  - [10.2 Backend Production Configuration (`application-prod.yml`)](#102-backend-production-configuration-application-prodyml)
  - [10.3 Production Database and Storage Considerations](#103-production-database-and-storage-considerations)
  - [10.4 Step-by-Step Deployment Guide, Public URLs & Group Demo Script](#104-step-by-step-deployment-guide-public-urls--group-demo-script)
  - [10.5 Deployment Evidence Placeholders](#105-deployment-evidence-placeholders)
- [Chapter 11: Results and Discussion](#chapter-11-results-and-discussion)
  - [11.1 Project Achievements and Implemented Scope](#111-project-achievements-and-implemented-scope)
  - [11.2 Addressing the Original Problem](#112-addressing-the-original-problem)
  - [11.3 Technical Challenges and Implemented Solutions](#113-technical-challenges-and-implemented-solutions)
  - [11.4 Teamwork Challenges and Lessons Learned](#114-teamwork-challenges-and-lessons-learned)
  - [11.5 Current Limitations](#115-current-limitations)
- [Chapter 12: Conclusion and Future Work](#chapter-12-conclusion-and-future-work)
  - [12.1 Overall Conclusion](#121-overall-conclusion)
  - [12.2 Software Engineering Practices Applied](#122-software-engineering-practices-applied)
  - [12.3 Potential Improvements and Future Features](#123-potential-improvements-and-future-features)
- [References](#references)
- [Appendices](#appendices)

---

## Final Submission Checklist & Evidence Index (Instructor Rubric Alignment)

This section maps the **Software Engineering Tools and Practices** final submission requirements (**Section 8**) directly to the verified evidence and screenshot drop-in slots inside this report.

| Section 8 Requirement | Where Documented | Required Links / Evidence | Status |
| :--- | :--- | :--- | :--- |
| **Project title, brief description, and group member names** | [Cover Page](#cover-page), [Chapter 1](#chapter-1-introduction), [Chapter 2](#chapter-2-project-overview) | EthioTour title, backend + CI/CD scope, Mikiyas Hulualem, Sosina Hailu, Muluneh Babush (+ Student IDs) | Ready *(insert Student IDs)* |
| **Jira project link showing tasks and progress** | [Chapter 5](#chapter-5-project-management-using-jira) | https://mikiyashulualem.atlassian.net/jira/software/projects/ETD/boards/4 + Figures 5.1–5.3 | Live Verified *(62 Done, 17 To Do — insert screenshots)* |
| **GitHub repository link showing branches, commits, PRs, and individual contributions** | [Chapter 6](#chapter-6-git-and-github-collaboration) | https://github.com/Mikiyas97/EthioTour + Figures 6.1–6.5 (Repo, Branches, Commits, PRs, Contributors) | Verified in Git *(insert GitHub screenshots)* |
| **Evidence of testing and test results** | [Chapter 8](#chapter-8-software-testing) | Verified `./mvnw.cmd test` (**86/86 passed**), `oxlint` (**0 errors**), `vite build` + Figures 8.1–8.3 (Maven terminal, Postman, Frontend lint/build) | Automated Verified *(insert screenshots)* |
| **CI/CD workflow configuration and evidence of automated checks & deployment** | [Chapter 9](#chapter-9-devops-and-cicd) | `.github/workflows/ci-cd.yml` (`backend-ci`, `frontend-ci`, `deploy`) + Figures 9.2–9.4 (Passing run, Failure/fix, Secrets) | Workflow Verified *(insert Actions screenshots)* |
| **Public URL of the deployed application and group demonstration** | [Chapter 10](#chapter-10-hosting-and-deployment) | Public Render Backend URL + Public Vercel/Netlify Frontend URL + Figures 10.2–10.4 + 5-min Demo Guide | `[TO BE VERIFIED]` *(deploy & insert URLs/screenshots)* |

---

## Chapter 1: Introduction

### 1.1 Background

Ethiopia is home to one of Africa's richest concentrations of UNESCO World Heritage sites, ancient religious architecture, endemic wildlife ecosystems, volcanic landscapes, and living cultural festivals—from the rock-hewn churches of Lalibela and the castles of Gondar to the Simien and Bale Mountains, the Danakil Depression, Harar Jugol, and the Omo Valley. Despite this diversity, digital travel discovery and planning information for domestic and international travelers is frequently fragmented across static blogs, disconnected spreadsheets, and informal tour listings.

Within the **Software Engineering Tools and Practices** course at **Debre Berhan University**, the **EthioTour** project was designed and built as a full-stack web platform backed by a modular, production-structured **Spring Boot REST API**. This report documents the engineering design, implementation, testing, project management, Git collaboration, CI/CD automation, and deployment configuration of the **EthioTour Backend System**, while contextualizing its REST API contract with the React frontend and complete DevOps pipeline.

### 1.2 Problem Statement

Travelers planning trips across Ethiopia and platform administrators curating regional tourism catalogs face several interrelated problems:

1. **Fragmented Tourism Data:** Essential details—such as regional classifications, entry fees in Ethiopian Birr (ETB), Ethiopian Local Time (`LT`/`LC`) opening hours, cultural etiquette notes, safety advisories, and nearby accommodations—are rarely consolidated in a structured, queryable system.
2. **Lack of Structured Trip & Booking Workflows:** Prospective visitors lack a unified backend capable of storing saved favorites, organizing multi-day itineraries, estimating package pricing in USD or ETB, and preventing double-booking of limited hotel room inventory across overlapping dates.
3. **Insecure or Ad-Hoc Content Administration:** Without role-based access control (RBAC), validated media uploads, and schema-governed persistence, tourism content updates risk data corruption, privilege escalation, or unmoderated user submissions.
4. **Academic Engineering Process Rigor:** Beyond writing code, a software engineering team must coordinate tasks transparently (Jira), enforce branching and peer review (Git/GitHub), verify behavior with automated tests, and automate builds and deployments (GitHub Actions).

### 1.3 Proposed Solution

EthioTour solves these challenges through a **four-module Spring Boot 4.2.0 backend API** (`domain`, `service`, `repository`, `controller`) backed by a **MySQL** relational database managed via **Flyway** versioned SQL migrations (`V1`–`V11`). The backend provides:

- A rich, pre-seeded catalog covering **53 Ethiopian destinations** across **14 destination regions**, **11 curated region profiles**, **6 experiences**, **4 multi-day tour packages**, **4 cultural events/festivals**, **4 food & culture entries**, **96 accommodations**, **190 room inventory options**, and **4 travel guide reference sections**.
- Stateless **JWT access authentication** paired with **SHA-256 hashed opaque refresh tokens** supporting rotation, logout revocation, and account deactivation enforcement.
- Dedicated visitor workspaces for **favorites**, **multi-day trip itineraries**, **simulated tour and hotel bookings** (with room-overlap capacity checks), and **reviews**.
- An **AI Travel Guide ("Guzo")** backed by Google's **Gemini REST API** with primary/fallback model selection and deterministic offline fallback replies.
- A role-protected **Admin Console API** (`/api/v1/admin/**`) for KPI analytics, catalog CRUD, image uploads, booking status transitions, review visibility moderation, and user account management.

### 1.4 Objectives

#### General Objective
To design, implement, test, automate, and document a secure, maintainable, multi-module Spring Boot backend system for the EthioTour Ethiopian tourism platform using industry-standard software engineering tools and practices.

#### Specific Objectives
1. Establish a strict 4-module layered architecture (`domain`, `service`, `repository`, `controller`) verified by automated boundary tests (`ArchitectureDependencyTest`).
2. Design and migrate a normalized MySQL schema using Flyway (`V1`–`V11`) seeded with realistic Ethiopian tourism data and demo accounts.
3. Implement stateless JWT authentication, refresh-token rotation, BCrypt password hashing, and `ROLE_VISITOR` / `ROLE_ADMIN` authorization.
4. Expose versioned `/api/v1/...` REST endpoints with Jakarta Bean Validation, deterministic `BigDecimal` pricing, standardized `ApiResponse<T>` envelopes, and OpenAPI/Swagger documentation.
5. Verify system correctness through automated unit, repository, security, and end-to-end MockMvc integration tests.
6. Coordinate development using Jira (`ETD`), Git branching/PR reviews, and a GitHub Actions CI/CD pipeline targeting Render and Vercel/Netlify.

### 1.5 Project Scope

- **In Scope (Primary Focus):**
  - Complete EthioTour Spring Boot backend (`backend/domain`, `backend/service`, `backend/repository`, `backend/controller`).
  - MySQL persistence, Flyway SQL migrations (`V1`–`V11`), and H2 `MODE=MySQL` test configuration.
  - Security, JWT lifecycle, validation, global exception handling, Gemini AI client integration, and multipart image upload storage.
  - Automated backend test suites, GitHub Actions CI/CD pipeline (`.github/workflows/ci-cd.yml`), Jira task tracking (`ETD`), Git/GitHub collaboration, and deployment architecture.
- **In Scope (Interface Context Only):**
  - Brief explanation of how the React 19 + Vite frontend (`frontend/src/services/api.js`) consumes backend REST endpoints, attaches Bearer JWTs, refreshes expired tokens, and proxies `/api`, `/uploads`, and `/images`.
  - Inclusion of `frontend-ci` and frontend deployment hook in the shared CI/CD pipeline documentation as required by the course assessment rubric.
- **Out of Scope:**
  - Detailed frontend UI component design, CSS/Bootstrap theme implementation, and React state/layout internals.
  - Real payment gateway processing (bookings in EthioTour are explicitly **simulated bookings**).

### 1.6 Target Users

| User Persona | System Role | Primary Goals on EthioTour |
| :--- | :--- | :--- |
| **Unauthenticated Guest** | Public / Anonymous | Browse destinations, experiences, tour packages, events, food & culture, hotels, regions, approved reviews, travel guide sections, and ask Guzo AI. |
| **Registered Traveler** | `VISITOR` | Manage personal profile & currency/style preferences (`USD`/`ETB`), save/toggle favorites, build multi-day trip itineraries, submit/cancel simulated tour or hotel bookings, and write/delete reviews. |
| **Platform Administrator** | `ADMIN` | Monitor dashboard KPIs, create/update/publish/delete catalog items, upload validated images, manage booking statuses, moderate review visibility, update homepage hero/featured content, and activate/deactivate user accounts. |

### 1.7 Significance of the Project

1. **Practical Tourism Utility:** Consolidates 53 Ethiopian destinations, local pricing in ETB/USD, Ethiopian Local Time notes, and nearby accommodations into a structured API usable by web or future mobile/desktop clients.
2. **Engineering Rigor:** Demonstrates clean architectural separation, database migration discipline, secure token lifecycle management, and automated test coverage rather than monolithic controller-to-SQL code.
3. **Academic & Team Readiness:** Provides verifiable traceability across Jira (`ETD`), Git commits/branches, automated test execution, and GitHub Actions CI/CD workflows.

---

## Chapter 2: Project Overview

### 2.1 Project Description

EthioTour is an Ethiopian tourism discovery, itinerary planning, and simulated booking backend platform implemented in **Java 21** with **Spring Boot 4.2.0** and **MySQL**. It powers a single-page React frontend through a versioned REST API under `/api/v1/**`, returning uniform JSON envelopes (`ApiResponse<T>`) and OpenAPI 3 documentation.

### 2.2 Main Backend Features

1. **Health & Readiness Diagnostics:** Database-verified health endpoint (`GET /api/v1/health`) plus Spring Boot Actuator (`GET /actuator/health`).
2. **Authentication & Session Lifecycle:** Visitor registration (ignoring client-supplied roles), BCrypt password hashing, JWT access tokens, SHA-256 hashed refresh-token rotation, logout revocation, password change with token revocation, and active-account enforcement.
3. **Visitor Profile & Travel Preferences:** Auto-initialized profile records storing contact metadata, preferred currency (`USD`/`ETB`), travel style (`CULTURAL`, `ADVENTURE`, `LUXURY`, `BUDGET`, `FAMILY`, `SOLO`), travel interests, and self-deactivation.
4. **Public Tourism Catalog Discovery:** Searchable, filterable, paginated, allowlist-sorted endpoints for destinations, experiences, tour packages (with deterministic price estimator), events & festivals, food & culture, accommodations (with room options), regions, homepage site content, and travel guide sections.
5. **Favorites Management:** Polymorphic content-typed bookmarking (`DESTINATION`, `EXPERIENCE`, `TOUR_PACKAGE`, `ACCOMMODATION`) with toggle support, duplicate prevention, and batch-loaded catalog summaries.
6. **Trip Itinerary Builder:** User-owned trip creation with start/end date validation and day-numbered stop assignments across catalog types.
7. **Simulated Tour & Hotel Bookings:** Server-side total ETB calculation, unique reference generation (`ET-TR-XXXX` / `ET-HT-XXXX`), room capacity overlap verification for hotel date ranges, visitor cancellation, and admin status workflows.
8. **Traveler Reviews:** One-review-per-user-per-item enforcement, public published review listing with computed average rating and review count, user deletion, and admin publish/hide moderation.
9. **Guzo AI Travel Guide:** Context-grounded REST integration with Google Gemini (`gemini-flash-latest` with `gemini-flash-lite-latest` fallback) and graceful offline fallback responses when `GEMINI_API_KEY` is unconfigured or unreachable.
10. **Admin Operations & Media Uploads:** Role-restricted KPI dashboard, full catalog CRUD with publish toggles, user listing with booking counts, account status controls, homepage content editing, and magic-byte-verified image uploads up to 5 MB.

### 2.3 User Roles and Access Matrix

| Capability / Endpoint Group | Public Guest | `VISITOR` | `ADMIN` |
| :--- | :---: | :---: | :---: |
| Health check (`/api/v1/health`, `/actuator/health`) | Yes | Yes | Yes |
| Public catalog `GET` (`/destinations`, `/tours`, `/hotels`, `/events`, `/experiences`, `/food-culture`, `/regions`, `/site-content`, `/travel-guide`, `/reviews`) | Yes | Yes | Yes |
| Ask Guzo AI (`POST /api/v1/travel-guide/ask`) | Yes | Yes | Yes |
| Auth lifecycle (`/register`, `/login`, `/refresh`, `/logout`) | Yes | Yes | Yes |
| Current user & password (`/api/v1/auth/me`, `/change-password`) | No | Yes | Yes |
| Profile, Favorites, Trips, Visitor Bookings, Submit/Delete Own Review | No | Yes | Yes |
| Admin Dashboard, Catalog CRUD, Uploads, Booking Admin, User Admin, Review Moderation, Site Content Update (`/api/v1/admin/**`) | No | No (`403`) | Yes |

### 2.4 System Capabilities

- **Stateless Horizontal-Friendly Auth:** No HTTP session state; authorization is resolved per request from signed HMAC-SHA256+ JWT tokens and verified against current user `AccountStatus`.
- **Schema Governance:** `spring.jpa.hibernate.ddl-auto: validate` ensures Hibernate entities strictly match Flyway-migrated tables (`V1`–`V11`).
- **Allowlisted Dynamic Querying:** JPA `Specification` queries combined with `CatalogQuerySupport` prevent arbitrary property injection in `sort` query parameters and bound page sizes (`1`–`100`, or `1`–`50` on public destination/event endpoints).
- **N+1 Query Avoidance:** `FavoriteCatalogRepository` and `BookingRepository.countBookingsByUserIds` perform batch lookups when enriching favorites, trip items, and admin user lists.

### 2.5 Functional Requirements

| Req ID | Requirement Summary | Backend Implementation Module | Status |
| :--- | :--- | :--- | :--- |
| **FR-01** | Register visitor accounts securely with forced `VISITOR` role | `AuthController`, `AuthService`, `RegisterRequest` | Implemented |
| **FR-02** | Authenticate users and issue/rotate/revoke JWT & refresh tokens | `AuthController`, `JwtTokenProvider`, `RefreshTokenService` | Implemented |
| **FR-03** | Manage visitor profile, currency (`USD`/`ETB`), and travel style | `VisitorProfileController`, `VisitorProfileService` | Implemented |
| **FR-04** | Browse, search, filter, sort, and inspect 6 tourism catalogs & regions | `Destination*`, `Experience*`, `TourPackage*`, `EventFestival*`, `FoodCulture*`, `Accommodation*`, `Region*` | Implemented |
| **FR-05** | Calculate deterministic tour package estimates in USD or ETB | `TourPackageController`, `PackagePricingCalculator` | Implemented |
| **FR-06** | Save, toggle, list, and delete favorites without duplicates | `FavoriteController`, `FavoriteService`, `V6` | Implemented |
| **FR-07** | Create/update/delete trip itineraries and assign/remove stops | `TripController`, `TripService`, `Trip`, `V7` | Implemented |
| **FR-08** | Submit simulated tour and hotel bookings with room-overlap validation | `BookingController`, `BookingService`, `Booking` | Implemented |
| **FR-09** | Cancel own pending/confirmed bookings | `BookingController`, `Booking.cancelByOwner` | Implemented |
| **FR-10** | Submit, list, moderate, and delete reviews (one per user per item) | `ReviewController`, `AdminReviewController`, `ReviewService`, `V10` | Implemented |
| **FR-11** | Answer visitor travel questions via Guzo AI with catalog context | `TravelGuideController`, `TravelGuideService`, `GeminiTravelGuideClient` | Implemented |
| **FR-12** | View admin KPI metrics and recent bookings | `AdminDashboardController`, `AdminDashboardService` | Implemented |
| **FR-13** | Perform admin CRUD & publish toggles on catalog & site content | `Admin*Controller`, `SiteContentController` | Implemented |
| **FR-14** | Upload validated JPEG/PNG/WEBP/GIF images up to 5 MB | `AdminUploadController`, `WebMvcConfig`, `StorageProperties` | Implemented |
| **FR-15** | Manage user activation/deactivation and booking status transitions | `AdminUserController`, `AdminBookingController`, `UserAccountService` | Implemented |

### 2.6 Non-Functional Requirements

| Req ID | Category | Implemented Mechanism |
| :--- | :--- | :--- |
| **NFR-01** | **Security** | BCrypt password hashing; HMAC-SHA256+ JWT (`>= 32`-byte `JWT_SECRET` enforced at startup); SHA-256 hashed refresh tokens; `ROLE_ADMIN` path + `@PreAuthorize` enforcement; deactivated users rejected at login, refresh, and JWT filter. |
| **NFR-02** | **Maintainability** | Strict 4-module Maven architecture verified automatically by `ArchitectureDependencyTest`. |
| **NFR-03** | **Data Integrity** | Flyway SQL migrations (`V1`–`V11`), Hibernate `ddl-auto: validate`, unique constraints (`uk_users_email`, `uk_favorites_visitor_content`, `uk_trip_items_unique`, `uk_reviews_user_item`, `uk_bookings_reference`), and foreign keys with cascade rules. |
| **NFR-04** | **Financial Precision** | `BigDecimal` arithmetic with scale `2` and `RoundingMode.HALF_UP` in `PackagePricingCalculator` and `Booking`. |
| **NFR-05** | **Input Validation & Error Consistency** | Jakarta Bean Validation (`@Valid`) plus `GlobalExceptionHandler` translating errors into `ApiResponse` with `DomainErrorCode` (`VALIDATION_ERROR`, `UNAUTHORIZED`, `FORBIDDEN`, `NOT_FOUND`, `CONFLICT`, `BUSINESS_RULE_VIOLATION`, `INTERNAL_ERROR`). |
| **NFR-06** | **External Service Resilience** | `GeminiTravelGuideClient` sets 6s connect / 15s read timeouts, retries with `gemini-flash-lite-latest`, and returns a grounded fallback answer on failure or missing API key. |
| **NFR-07** | **Upload Safety** | `AdminUploadController` checks 5 MB size cap, MIME type allowlist, file magic-byte signatures, UUID filename generation, and normalized path traversal guard. |
| **NFR-08** | **Observability** | SLF4J structured logging (`DEBUG` in `dev`, `INFO` in `prod`) and `/api/v1/health` + `/actuator/health` probes. |

### 2.7 Project Limitations and Scope Evolution

1. **Simulated Bookings Only:** Bookings do not integrate with real payment processors or external GDS/hotel reservation systems; `BookingStatus` transitions are managed internally by visitors (cancel) and administrators.
2. **Local Filesystem Image Storage:** Uploaded images are stored on local disk (`backend/uploads/images`), which requires persistent volume mounting in PaaS hosting (such as Render) or future migration to object storage (S3/Cloudinary).
3. **Evolution from Initial Jira Specifications:**
   - Early planning (`ETD-3`, `CONTRIBUTING.md`, `backend/README.md`) targeted **PostgreSQL**, whereas the production codebase was refactored in commit `b9aa397` to **MySQL** (`mysql-connector-j`, `flyway-mysql`, H2 `MODE=MySQL`). (Note: `HealthController` OpenAPI text and `CONTRIBUTING.md` still retain legacy "PostgreSQL" wording.)
   - Early Jira tasks `ETD-48`, `ETD-49`, `ETD-50` planned a 5-category trip budget backend module; during monorepo integration, planning features were consolidated into the `trips` and `trip_items` itinerary schema (`V7`) and deterministic package estimator (`PackagePricingCalculator`).
   - Early Jira tasks `ETD-57`/`ETD-59`/`ETD-60` described `pending -> approved/rejected` review states; the implemented `reviews` table (`V10`) and `AdminReviewController` instead use a `published` boolean (`DEFAULT TRUE`) with admin toggle and deletion.
   - Early Jira task `ETD-58` planned visitor review update/own-review listing endpoints; `ReviewController` currently implements public item review listing (`GET`), creation (`POST`, returning `409 CONFLICT` on duplicates), and deletion (`DELETE`).

---

## Chapter 3: System Analysis and Design

### 3.1 System Architecture

EthioTour follows a decoupled **Client–Server REST Architecture**. External clients (primarily the React 19 SPA, Swagger UI, or Postman/API clients) communicate over HTTP/JSON with the Spring Boot backend, which enforces stateless security, executes domain-isolated business logic, persists state in MySQL, reads/writes local image assets, and optionally invokes the Google Gemini API.

```mermaid
flowchart LR
    subgraph Clients["External Clients"]
        FE["React 19 + Vite SPA\n(frontend/)"]
        SW["Swagger UI / Postman\n(/swagger-ui.html)"]
    end

    subgraph Backend["EthioTour Spring Boot 4.2.0 Backend (backend/)"]
        SEC["Spring Security + CorsConfiguration\n+ JwtAuthenticationFilter"]
        CTRL["controller module\nREST Controllers, DTOs,\nGlobalExceptionHandler, OpenAPI"]
        SVC["service module\nUse Cases, @Transactional,\nRepository Ports"]
        DOM["domain module\nModels, Enums, Value Objects,\nDomainException"]
        REPO["repository module\nSpring Data JPA, Specifications,\nFlyway Migrations (V1-V11)"]
        AI["GeminiTravelGuideClient\n(RestClient)"]
        FS["WebMvcConfig + AdminUploadController\n(/uploads/images/**)"]
    end

    subgraph Infra["Persistence & External Services"]
        DB[("MySQL Database\n(19 Tables)\n[H2 MODE=MySQL in test]")]
        GEMINI["Google Gemini API\n(generativelanguage.googleapis.com)"]
        DISK[("Local Storage\nbackend/uploads/images/")]
    end

    FE -->|"HTTPS/JSON + Bearer JWT\n(/api/v1/**)"| SEC
    SW -->|"HTTP/JSON"| SEC
    SEC --> CTRL
    CTRL --> SVC
    SVC --> DOM
    SVC --> REPO
    REPO --> DOM
    REPO -->|"JDBC / JPA / Flyway"| DB
    SVC -->|"TravelGuideAiClient"| AI
    AI -->|"REST POST :generateContent"| GEMINI
    CTRL --> FS
    FS --> DISK
```

*Caption: Figure 3.1 — EthioTour high-level backend system architecture.*

### 3.2 Use-Case Diagram

```mermaid
flowchart LR
    Guest(["Public Guest"])
    Visitor(["Authenticated Visitor\n(ROLE_VISITOR)"])
    Admin(["Administrator\n(ROLE_ADMIN)"])

    subgraph AuthSys["Authentication & Profile"]
        UC1["Register Account"]
        UC2["Login & Refresh JWT / Logout"]
        UC3["Manage Profile, Preferences & Password"]
    end

    subgraph DiscoverySys["Tourism Discovery & AI"]
        UC4["Browse & Filter Destinations, Tours,\nHotels, Events, Experiences, Food, Regions"]
        UC5["Estimate Tour Package Price (USD/ETB)"]
        UC6["Ask Guzo AI Travel Guide"]
    end

    subgraph PlannerSys["Traveler Workspace"]
        UC7["Save / Toggle Favorites"]
        UC8["Build Multi-Day Trip Itineraries"]
        UC9["Create & Cancel Tour / Hotel Bookings"]
        UC10["Submit & Delete Reviews"]
    end

    subgraph AdminSys["Admin Operations"]
        UC11["View Dashboard KPIs & User Histories"]
        UC12["CRUD Catalog & Publish Toggles"]
        UC13["Upload Images & Edit Homepage Content"]
        UC14["Manage Booking Statuses, Reviews & User Status"]
    end

    Guest --> UC1
    Guest --> UC2
    Guest --> UC4
    Guest --> UC5
    Guest --> UC6

    Visitor --> UC2
    Visitor --> UC3
    Visitor --> UC4
    Visitor --> UC5
    Visitor --> UC6
    Visitor --> UC7
    Visitor --> UC8
    Visitor --> UC9
    Visitor --> UC10

    Admin --> UC2
    Admin --> UC11
    Admin --> UC12
    Admin --> UC13
    Admin --> UC14
```

*Caption: Figure 3.2 — Role-based use-case overview for EthioTour.*

### 3.3 Backend Multi-Module Architecture

The backend (`backend/pom.xml`) is structured as a Maven multi-module reactor containing four JAR modules with strict one-way dependency rules:

```text
controller  ──►  service  ──►  domain
     │                           ▲
     └──────────►  repository ───┘
                       │
                       └────► service (implements repository port interfaces)
```

| Maven Module | Package Root | Responsibility | Framework Restrictions (Verified by `ArchitectureDependencyTest`) |
| :--- | :--- | :--- | :--- |
| **`domain`** | `com.ethiotour.backend.domain` | Pure business models (`User`, `Booking`, `Trip`, `Favorite`, `Review`, etc.), enums (`Role`, `BookingStatus`, `ContentType`, `DomainErrorCode`), value objects (`PackagePricingCalculator`), and `DomainException`. | **Zero** Spring, JPA, Servlet, controller, service, or repository imports. Only JUnit/AssertJ in test scope. |
| **`service`** | `com.ethiotour.backend.service` | Application use cases, `@Transactional` boundaries, repository port interfaces (`service/repository/*`), `AccessTokenService`, and `TravelGuideAiClient` interface. | No `controller`, `dto`, `security`, `exception`, `jakarta.persistence`, or `org.springframework.web` imports. Uses `spring-context`, `spring-tx`, `spring-data-commons`, `spring-security-crypto`. |
| **`repository`** | `com.ethiotour.backend.repository` | JPA entities (`repository/entity/*`), Spring Data `JpaRepository` interfaces (`repository/jpa/*`), `CatalogSpecifications`, `EntityCodec`, adapter implementations (`Jpa*Repository`), and Flyway SQL migrations (`V1`–`V11`). | May depend on `domain` and `service.repository.*` ports only; forbidden from importing `controller`, `dto`, `security`, `config`, or `exception`. |
| **`controller`** | `com.ethiotour.backend` | Spring Boot entry point (`BackendApplication`), REST controllers (`*Controller`), request/response DTO records (`dto/request/*`, `dto/response/*`), `GlobalExceptionHandler`, `SecurityConfig`, `JwtTokenProvider`, `JwtAuthenticationFilter`, `OpenApiConfig`, `WebMvcConfig`, and `GeminiTravelGuideClient`. | Forbidden from importing `com.ethiotour.backend.repository` or `jakarta.persistence`; security package cannot import controllers. |

This design prevents "anemic domain + controller-to-repository leakage" and allows domain rules (such as `PackagePricingCalculator` and `Booking` price/status invariants) to be tested in milliseconds without booting Spring or a database.

### 3.4 Database Architecture and ER Diagram

Database schema evolution is governed exclusively by **Flyway** (`backend/repository/src/main/resources/db/migration/V1__*.sql` through `V11__*.sql`), with `spring.jpa.hibernate.ddl-auto: validate` preventing silent schema drift.

#### Summary of Flyway Migrations

| Migration | Purpose |
| :--- | :--- |
| `V1__create_users_table.sql` | Creates `users` table with `CHAR(36)` UUID PK and unique `email` constraint. |
| `V2__create_refresh_tokens_table.sql` | Creates `refresh_tokens` table (`token_hash` unique SHA-256, FK to `users` `ON DELETE CASCADE`). |
| `V3__create_visitor_profiles_table.sql` | Creates `visitor_profiles` 1:1 table (`uk_visitor_profiles_user_id`, currency/style/interests). |
| `V4__create_tourism_catalog_tables.sql` | Creates `destinations`, `experiences`, `tour_packages`, `events_festivals`, `food_culture`, and `accommodations` tables with indexes. |
| `V5__seed_tourism_catalog.sql` | Seeds **53 destinations** across 14 regions, **6 experiences**, **4 tour packages**, **4 events**, **4 food & culture items**, and **4 initial accommodations**. |
| `V6__create_favorites_table.sql` | Creates `favorites` table with `uk_favorites_visitor_content` and `CHECK` constraint on `content_type`. |
| `V7__extend_catalog_and_add_frontend_tables.sql` | Adds rich metadata & `published` flags to catalog tables; creates `tour_itinerary_days`, `accommodation_rooms`, `regions`, `bookings`, `trips`, `trip_items`, `site_content`, and `travel_guide_sections`. |
| `V8__seed_frontend_data_and_demo_users.sql` | Seeds **11 regions**, **4 tour itinerary days**, **6 rooms**, **1 site_content**, **4 travel guide sections**, **3 demo users** (`traveler@ethiotour.demo`, `elena@ethiotour.demo`, `admin@ethiotour.demo`), **3 profiles**, **2 demo bookings**, and **1 demo trip (4 items)**. |
| `V9__update_site_content_hero_title.sql` | Updates seeded homepage `hero_title` in `site_content`. |
| `V10__create_reviews_table.sql` | Creates `reviews` table with `uk_reviews_user_item` (one review per user per catalog item) and `idx_reviews_item`. |
| `V11__seed_destination_details_and_nearby_hotels.sql` | Enriches destination cultural/safety/fee/opening-hour metadata and seeds **92 additional accommodations** (96 total) and **184 rooms** (190 total). |

#### Entity-Relationship Diagram

```mermaid
erDiagram
    USERS ||--o| VISITOR_PROFILES : "has profile"
    USERS ||--o{ REFRESH_TOKENS : "owns tokens"
    USERS ||--o{ FAVORITES : "saves"
    USERS ||--o{ TRIPS : "plans"
    USERS ||--o{ BOOKINGS : "submits"
    USERS ||--o{ REVIEWS : "writes"

    DESTINATIONS ||--o{ EXPERIENCES : "hosts"
    TOUR_PACKAGES ||--o{ TOUR_ITINERARY_DAYS : "contains"
    ACCOMMODATIONS ||--o{ ACCOMMODATION_ROOMS : "offers"
    TRIPS ||--o{ TRIP_ITEMS : "includes"

    USERS {
        char36 id PK
        varchar email UK
        varchar password_hash
        varchar full_name
        varchar role
        varchar status
    }
    VISITOR_PROFILES {
        char36 id PK
        char36 user_id UK
        varchar display_name
        varchar preferred_currency
        varchar travel_style
        text travel_interests
    }
    REFRESH_TOKENS {
        char36 id PK
        char36 user_id FK
        varchar token_hash UK
        datetime expires_at
        boolean revoked
    }
    DESTINATIONS {
        char36 id PK
        varchar code UK
        varchar slug UK
        varchar name
        varchar region
        varchar category
        decimal entry_fee_etb
        boolean unesco
        boolean featured
        boolean published
    }
    EXPERIENCES {
        char36 id PK
        varchar slug UK
        char36 destination_id FK
        integer duration_hours
        decimal price_usd
        boolean published
    }
    TOUR_PACKAGES {
        char36 id PK
        varchar slug UK
        integer duration_days
        decimal base_price_usd
        decimal price_per_person_etb
        boolean published
    }
    TOUR_ITINERARY_DAYS {
        char36 id PK
        char36 tour_package_id FK
        integer day_number
        varchar title
        char36 destination_id
    }
    ACCOMMODATIONS {
        char36 id PK
        varchar slug UK
        varchar accommodation_type
        varchar price_tier
        decimal nightly_rate_usd
        decimal min_price_etb
        boolean published
    }
    ACCOMMODATION_ROOMS {
        char36 id PK
        char36 accommodation_id FK
        varchar name
        integer capacity
        decimal price_per_night_etb
        integer available_count
    }
    BOOKINGS {
        char36 id PK
        varchar reference_code UK
        varchar booking_type
        char36 user_id FK
        char36 item_id
        char36 room_id
        varchar status
        decimal total_price_etb
    }
    TRIPS {
        char36 id PK
        char36 user_id FK
        varchar title
        date start_date
        date end_date
    }
    TRIP_ITEMS {
        char36 id PK
        char36 trip_id FK
        varchar content_type
        char36 item_id
        integer day_number
    }
    FAVORITES {
        char36 id PK
        char36 visitor_id FK
        varchar content_type
        char36 content_id
    }
    REVIEWS {
        char36 id PK
        char36 user_id FK
        varchar content_type
        char36 content_id
        integer rating
        boolean published
    }
    EVENTS_FESTIVALS {
        char36 id PK
        varchar slug UK
        varchar event_month
        date event_date
    }
    FOOD_CULTURE {
        char36 id PK
        varchar slug UK
        varchar item_type
    }
    REGIONS {
        char36 id PK
        varchar slug UK
        varchar name
    }
    SITE_CONTENT {
        char36 id PK
        varchar hero_title
        boolean promo_enabled
    }
    TRAVEL_GUIDE_SECTIONS {
        char36 id PK
        varchar slug UK
        integer sort_order
    }
```

*Caption: Figure 3.3 — EthioTour MySQL Entity-Relationship Diagram (19 Flyway-managed tables).*

> **Design Note on Polymorphic References:** `favorites`, `trip_items`, `bookings`, and `reviews` reference catalog items across multiple tables using `(content_type, item_id)` or `(booking_type, item_id)` instead of nullable multi-column foreign keys. Referential validity is enforced at the service layer (`FavoriteCatalogRepository.findSummary`, `TourPackageRepository`, `AccommodationRepository`) before persistence, and uniqueness is enforced at the database level (`uk_favorites_visitor_content`, `uk_trip_items_unique`, `uk_reviews_user_item`).

### 3.5 API Design and Standardized Envelopes

All REST endpoints are versioned under `/api/v1/` and return `ApiResponse<T>` (`@JsonInclude(NON_NULL)`):

```json
{
  "success": true,
  "message": "Success",
  "data": { },
  "timestamp": "2026-12-21T09:00:00Z"
}
```

Collection endpoints wrap payloads inside `PagedResponse<T>`:
- `content`: array of DTOs
- `page`: zero-based page index
- `size`: page size
- `totalElements`: total matching records
- `totalPages`: total pages
- `last`: boolean indicator for final page

Errors are mapped centrally by `GlobalExceptionHandler` (`@RestControllerAdvice`) from `DomainErrorCode` and Jakarta validation exceptions to consistent HTTP status codes:

| `DomainErrorCode` / Exception | HTTP Status | Error Payload Behavior |
| :--- | :---: | :--- |
| `VALIDATION_ERROR`, `MethodArgumentNotValidException`, `ConstraintViolationException`, `HttpMessageNotReadableException`, `MethodArgumentTypeMismatchException` | `400 Bad Request` | Includes `errorCode: "VALIDATION_ERROR"` and optional `errors: [{ field, message }]`. |
| `UNAUTHORIZED`, `AuthenticationException` | `401 Unauthorized` | Returns `errorCode: "UNAUTHORIZED"`. |
| `FORBIDDEN`, `AccessDeniedException` | `403 Forbidden` | Returns `errorCode: "FORBIDDEN"`. |
| `NOT_FOUND`, `NoResourceFoundException` | `404 Not Found` | Returns `errorCode: "NOT_FOUND"`. |
| `CONFLICT` | `409 Conflict` | Returns `errorCode: "CONFLICT"` (duplicate email, duplicate favorite/review/trip item, or overlapping room overbooking). |
| `BUSINESS_RULE_VIOLATION` | `422 Unprocessable Content` | Returns `errorCode: "BUSINESS_RULE_VIOLATION"` (`HttpStatus.UNPROCESSABLE_CONTENT`). |
| `INTERNAL_ERROR`, unhandled `Exception` | `500 Internal Server Error` | Logs full stack trace server-side; returns sanitized generic message to client. |

### 3.6 Authentication, Authorization, and Request Workflow

EthioTour uses **stateless JWT access tokens** (`15` minutes / `900,000 ms` default) paired with **opaque 48-byte URL-safe Base64 refresh tokens** (`7` days / `604,800,000 ms` default) stored as **SHA-256 hex digests** in `refresh_tokens`.

```mermaid
sequenceDiagram
    actor Client as Client (React SPA / Postman)
    participant Filter as JwtAuthenticationFilter
    participant Security as SecurityConfig / RBAC
    participant AuthCtrl as AuthController
    participant AuthSvc as AuthService & RefreshTokenService
    participant DB as MySQL (users, refresh_tokens)

    Client->>AuthCtrl: POST /api/v1/auth/login (email, password)
    AuthCtrl->>AuthSvc: login(email, rawPassword)
    AuthSvc->>DB: findByEmail(normalizedEmail)
    AuthSvc->>AuthSvc: BCrypt verify & check user.isActive()
    AuthSvc->>DB: Save SHA-256(refreshToken)
    AuthCtrl-->>Client: 200 OK { accessToken (JWT), refreshToken, user }

    Client->>Filter: GET /api/v1/bookings (Authorization: Bearer JWT)
    Filter->>Filter: JwtTokenProvider.parseValidUserId(token)
    Filter->>DB: CustomUserDetailsService.loadUserById(userId)
    alt Token valid & user ACTIVE
        Filter->>Security: Set SecurityContext (ROLE_VISITOR / ROLE_ADMIN)
        Security-->>Client: 200 OK (Controller response)
    else Token invalid, expired, or user DEACTIVATED
        Filter->>Filter: Clear SecurityContext
        Security-->>Client: 401 UNAUTHORIZED (JSON error envelope)
    end

    Client->>AuthCtrl: POST /api/v1/auth/refresh { refreshToken }
    AuthCtrl->>AuthSvc: refreshSession(rawRefreshToken)
    AuthSvc->>DB: Find by SHA-256, verify !revoked & !expired, mark old token revoked
    AuthSvc->>DB: Verify user.isActive(), save new SHA-256 refreshToken
    AuthCtrl-->>Client: 200 OK { new accessToken, new refreshToken }
```

*Caption: Figure 3.4 — Stateless JWT authentication, active-account enforcement, and refresh-token rotation sequence.*

#### Booking Status Lifecycle

```mermaid
stateDiagram-v2
    [*] --> PENDING: POST /api/v1/bookings/tours or /hotels
    PENDING --> CONFIRMED: Admin PATCH /api/v1/admin/bookings/{id}/status
    PENDING --> REJECTED: Admin PATCH /api/v1/admin/bookings/{id}/status
    PENDING --> CANCELLED: Owner PATCH /api/v1/bookings/{id}/cancel
    CONFIRMED --> COMPLETED: Admin PATCH /api/v1/admin/bookings/{id}/status
    CONFIRMED --> CANCELLED: Owner PATCH /api/v1/bookings/{id}/cancel
```

*Caption: Figure 3.5 — Booking status transitions (`BookingStatus` enum and `Booking` domain rules).*

### 3.7 Component Communication (Frontend-to-Backend REST Contract)

Although the React 19 frontend (`frontend/`) is outside the implementation scope of this report, its API integration layer (`frontend/src/services/api.js` and `frontend/vite.config.js`) illustrates how clients consume the backend:

- **Development Proxy:** Vite proxies `/api`, `/uploads`, and `/images` to `http://localhost:8080`.
- **Production Base URL:** Configurable via `VITE_API_BASE_URL` in production builds.
- **Automatic Token Refresh:** `apiRequest()` attaches `Authorization: Bearer <accessToken>` from client storage; on `401 Unauthorized`, a singleton `refreshAccessToken()` promise calls `POST /api/v1/auth/refresh`, updates stored tokens, and retries the original request once before invoking `onAuthFailure()`.
- **File Uploads:** `api.uploadImage(file)` sends `multipart/form-data` directly to `POST /api/v1/admin/uploads/images`.

---

## Chapter 4: Technologies and Development Environment

### 4.1 Technology Stack Summary

| Technology | Version (Verified) | Purpose | Where It Is Used |
| :--- | :--- | :--- | :--- |
| **Java (Temurin JDK)** | 21 LTS | Primary backend programming language | All 4 modules in `backend/` (`java.version = 21`) |
| **Spring Boot** | 4.2.0 | Application runtime, DI, auto-configuration | `backend/pom.xml`, `BackendApplication.java` |
| **Apache Maven / Wrapper** | Wrapper 3.3.4 / Maven 3.10.2 | Multi-module build & dependency management | `backend/pom.xml`, `mvnw`, `mvnw.cmd` |
| **Spring Web MVC** | (Spring Boot 4.2.0) | REST controllers, JSON serialization, static `/uploads` | `backend/controller` |
| **Spring Security** | (Spring Boot 4.2.0) | Stateless filter chain, RBAC (`@PreAuthorize`), BCrypt | `SecurityConfig.java`, `security/` |
| **JJWT (`io.jsonwebtoken`)** | 0.12.6 | HMAC-SHA256+ JWT creation and parsing | `JwtTokenProvider.java` |
| **Spring Data JPA / Hibernate** | Hibernate ORM 7.4.15 | ORM persistence, dynamic `Specification` queries | `backend/repository` |
| **MySQL / MySQL Connector/J** | Runtime driver | Primary relational database for `dev` and `prod` | `application.yml`, `repository/pom.xml` |
| **Flyway (`flyway-mysql`)** | (Spring Boot 4.2.0) | Versioned SQL schema migrations and seed data | `backend/repository/src/main/resources/db/migration/V1`–`V11` |
| **H2 Database** | 2.5.252 (`MODE=MySQL`) | In-memory SQL engine for automated test execution | `application-test.yml`, `repository` & `controller` tests |
| **Jakarta Bean Validation** | (Spring Boot 4.2.0) | Declarative DTO input validation (`@Valid`, `@Pattern`) | `dto/request/*`, `GlobalExceptionHandler` |
| **Springdoc OpenAPI / Swagger UI** | 3.3.0 | Interactive OpenAPI v3 specification & UI | `OpenApiConfig.java`, `/swagger-ui.html`, `/v3/api-docs` |
| **Spring Boot Actuator** | (Spring Boot 4.2.0) | Operational `/actuator/health` & `/actuator/info` | `controller/pom.xml`, `application.yml` |
| **Lombok** | (Spring Boot 4.2.0) | Optional compile-time annotation processor | `backend/pom.xml`, `controller/pom.xml` |
| **Google Gemini REST API** | `v1beta` (`gemini-flash-latest`) | AI-powered Guzo travel assistant via `RestClient` | `GeminiTravelGuideClient.java` |
| **JUnit 5, AssertJ, Mockito, MockMvc** | (Spring Boot Test) | Unit, repository, architecture, and HTTP integration tests | `*/src/test/java/` |
| **Git & GitHub** | Git / GitHub | Distributed version control, branching, PR code reviews | `https://github.com/Mikiyas97/EthioTour` |
| **Atlassian Jira** | Project `ETD` | Agile Epic/Story/Subtask tracking and assignment | `[TO BE VERIFIED: Jira URL]` |
| **GitHub Actions** | `actions/checkout@v4`, `setup-java@v4`, `setup-node@v4` | Automated CI testing, build, and deploy webhook triggers | `.github/workflows/ci-cd.yml` |
| **Render & Vercel/Netlify** | PaaS / Static Hosting | Configured deploy hook targets in CI/CD (`[TO BE VERIFIED]`) | `.github/workflows/ci-cd.yml` |
| **React, Vite, Bootstrap, Leaflet, Oxlint** | React 19.3.1, Vite 8.4.3, Oxlint 1.97.0 | External SPA client & frontend CI pipeline target | `frontend/` (interface & CI context) |

### 4.2 Backend Installation Prerequisites

1. **Java Development Kit (JDK):** Java 21 LTS (e.g., Eclipse Temurin 21). *(Note: Tests were also verified compiling and passing under JDK 25 targeting `--release 21`.)*
2. **Maven:** No global installation required; use the included Maven Wrapper (`./mvnw` on macOS/Linux or `.\mvnw.cmd` on Windows, which provisions Maven 3.10.2).
3. **Database:** MySQL 8.0+ server running locally or remotely (for `dev` and `prod` profiles). The `test` profile runs automatically against H2 in `MODE=MySQL` without requiring MySQL.
4. **Optional API Keys:** Google Gemini API key (`GEMINI_API_KEY`) for live Guzo AI responses (the backend falls back gracefully if omitted).

### 4.3 Environment Configuration Variables

Configuration is loaded by `application.yml` from `backend/.env` (optional file import) or process environment variables (`backend/.env.example`):

| Variable | Default (`application.yml`) | Description |
| :--- | :--- | :--- |
| `SPRING_PROFILES_ACTIVE` | `dev` | Active Spring profile (`dev`, `prod`, or `test`). |
| `SERVER_PORT` | `8080` | Embedded Tomcat HTTP port. |
| `DB_URL` | `jdbc:mysql://localhost:3306/ethiotour?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&createDatabaseIfNotExist=true` | JDBC connection string (automatically creates the `ethiotour` database if missing in local dev). |
| `DB_USERNAME` | `root` | MySQL database username. |
| `DB_PASSWORD` | *(empty)* | MySQL database password. |
| `FLYWAY_ENABLED` | `true` | Enables automatic execution of `V1`–`V11` SQL migrations on startup. |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:3000,http://localhost:5173` | Comma-separated allowed client origin patterns. |
| `JWT_SECRET` | *(required, `>= 32` chars)* | HMAC-SHA256+ signing secret; application fails fast at startup if missing or under 32 bytes. |
| `JWT_ACCESS_EXPIRATION_MS` | `900000` (15 min) | Access JWT lifetime in milliseconds. |
| `JWT_REFRESH_EXPIRATION_MS` | `604800000` (7 days) | Opaque refresh token lifetime in milliseconds. |
| `GEMINI_API_KEY` | *(empty)* | Google Gemini API key (`x-goog-api-key` header). |
| `GEMINI_MODEL` | `gemini-flash-latest` | Primary Gemini model (`gemini-flash-lite-latest` used as fallback). |
| `GEMINI_BASE_URL` | `https://generativelanguage.googleapis.com/v1beta` | Gemini REST API base URL. |
| `SWAGGER_ENABLED` | `false` (`prod` only) | Controls `/swagger-ui.html` and `/v3/api-docs` in `prod` (always enabled in `dev`). |

### 4.4 Local Setup, Migration, and Execution Commands

All commands below were verified against `backend/pom.xml`, `backend/.env.example`, and `README.md`:

```bash
# 1. Clone the repository
git clone https://github.com/Mikiyas97/EthioTour.git
cd EthioTour

# 2. Create backend environment file from template
cp backend/.env.example backend/.env
# Edit backend/.env to set DB_USERNAME, DB_PASSWORD, and a 32+ character JWT_SECRET

# 3. Run the entire backend automated test suite (no MySQL required; uses H2 MODE=MySQL)
cd backend
./mvnw.cmd test      # Windows PowerShell / CMD
./mvnw test          # macOS / Linux

# 4. Build all 4 Maven modules and package the Spring Boot executable JAR
./mvnw.cmd package -DskipTests

# 5. Start the Spring Boot backend (runs Flyway V1-V11 migrations automatically against MySQL)
./mvnw.cmd -pl controller spring-boot:run   # Windows
./mvnw -pl controller spring-boot:run       # macOS / Linux
```

#### Post-Startup Verification URLs (Local `dev` Profile)

- **API Health Check:** `http://localhost:8080/api/v1/health`
- **Actuator Health:** `http://localhost:8080/actuator/health`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON Spec:** `http://localhost:8080/v3/api-docs`

#### Seeded Demo Accounts (`V8__seed_frontend_data_and_demo_users.sql`)

| Role | Full Name | Email | Password |
| :--- | :--- | :--- | :--- |
| `VISITOR` | Abebe Bikila Jr. | `traveler@ethiotour.demo` | `demo123` |
| `VISITOR` | Elena Vance | `elena@ethiotour.demo` | `demo123` |
| `ADMIN` | Selamawit Tadesse | `admin@ethiotour.demo` | `admin123` |

---

## Chapter 5: Project Management Using Jira

### 5.1 Jira Project Setup and Board Configuration

The team organized project planning, work breakdown, and individual accountability in **Atlassian Jira** under project key **`ETD`** at **https://mikiyashulualem.atlassian.net/jira/software/projects/ETD/boards/4**. A total of **79 Jira work items** were created across **11 Epics**, **62 Stories**, and **6 Subtasks**, distributed across the three team members:
- **Mikiyas Hulualem:** 27 items (4 Epics, 23 Stories)
- **Sosina Hailu:** 26 items (4 Epics, 20 Stories, 2 Subtasks)
- **Muluneh Babush:** 26 items (3 Epics, 19 Stories, 4 Subtasks)

### 5.2 Methodology, Tool Usage Workflow, and States

Per `CONTRIBUTING.md` and `docs/EthioTour_Group_Project_Report.pdf`, the team followed a lightweight **Scrum** workflow in Jira (`ETD`) organized across **5 daily sprints (`day 1`–`day 5`)** and **11 Epics**, where Epics grouped functional domains, Stories represented user-facing or infrastructure increments, and Subtasks decomposed complex database migrations, API guards, and integration work.

#### How the Team Used Jira Step-by-Step

1. **Project & Epic Setup:** Created Jira project **`ETD`** and defined 11 high-level **Epics** (`ETD-1`, `ETD-13` through `ETD-22`) covering backend foundation, authentication, content catalog, profile, itinerary, budget, favorites, bookings, reviews, admin dashboard, and integration/release.
2. **Work Breakdown (Stories & Subtasks):** Decomposed Epics into **62 Stories** and **6 Subtasks** (`ETD-74`–`ETD-79`), each containing clear acceptance scope and mapped to one team member (`Mikiyas Hulualem`, `Sosina Hailu`, or `Muluneh Babush`).
3. **Traceability to Git:** Every branch (`feature/ETD-<id>-<short-name>`) and commit (`feat(ETD-<id>): ...` or `ETD-<id> ...`) included the Jira issue key so work in GitHub could be traced back to the Jira board.
4. **Progress Tracking Across Workflow States:**
   - **`To Do`** — Prioritized backlog items awaiting implementation.
   - **`In Progress`** — Items actively being developed on a feature branch.
   - **`Done`** — Completed items after code implementation, testing, and merging.

> **Live Jira Verification (December 21, 2026 via Atlassian API):** Querying `project = ETD` on `mikiyashulualem.atlassian.net` returned **79 total issues**: **62 `Done`** (58 Stories, 4 Subtasks: Mikiyas `23`, Muluneh `20`, Sosina `19`) and **17 `To Do`** (11 Epics `ETD-1`, `ETD-13`–`ETD-22`, 4 Stories `ETD-66`, `ETD-69`, `ETD-70`, `ETD-72`, and 2 Subtasks `ETD-78`, `ETD-79`). Although git commits on `main` already reference those remaining keys, the Jira board still lists those 17 items as `To Do` and should be transitioned to `Done` before taking final Jira screenshots.

### 5.3 Epics Overview

| Epic Key | Epic Name | Owner (Jira) | Scope Covered |
| :--- | :--- | :--- | :--- |
| `ETD-1` | Backend Foundation & Infrastructure | Mikiyas Hulualem | Maven multi-module setup, MySQL/Flyway, env vars, exception handling, `ApiResponse`, Swagger, CORS, health check |
| `ETD-13` | Authentication & Authorization | Mikiyas Hulualem | User schema, registration, JWT access & refresh tokens, `/me`, RBAC, account activation/revocation |
| `ETD-14` | Tourism Content Management | Sosina Hailu | Destinations (53), experiences, tour packages & estimates, events, food & culture, accommodations, admin CRUD |
| `ETD-15` | Visitor Profile & Preferences | Muluneh Babush | Visitor profile schema, preferences (`USD`/`ETB`, travel style/interests), ownership & status guards |
| `ETD-16` | Trip Planning & Itinerary Management | Sosina Hailu | Trip/day/item schema, CRUD, stop assignment, duplicate guard, itinerary tests |
| `ETD-17` | Trip Budget Management | Sosina Hailu | Planned 5-category trip budget schema, CRUD, server-side summary calculations *(see Section 5.5)* |
| `ETD-18` | Favorites Management | Muluneh Babush | Favorites schema with typed content references, duplicate constraint, add/toggle/list/delete endpoints |
| `ETD-19` | Demo Booking Management | Muluneh Babush | Simulated tour & hotel bookings, reference codes, room availability checks, cancellation, admin management |
| `ETD-20` | Reviews & Moderation | Sosina Hailu | Reviews schema, one-review-per-item constraint, public listing & stats, admin moderation |
| `ETD-21` | Admin Dashboard & Administration | Mikiyas Hulualem | Admin KPIs, visitor management, booking overview, admin-only RBAC across `/api/v1/admin/**` |
| `ETD-22` | Frontend Integration, Testing & Release | Mikiyas Hulualem | API integration across flows, security/regression/E2E tests, deployment & API documentation |

### 5.4 Team Member Responsibilities and Complete Jira Task Traceability

The table below cross-checks every team member's Jira assignments against the actual Jira snapshot, repository source code, and git commit history (`git log --all`).

| Team Member | Jira Issue IDs (79 Total) | Assigned Responsibilities (from Jira) | Implemented Contributions & Verification Status |
| :--- | :--- | :--- | :--- |
| **Mikiyas Hulualem** *(27 items)* | **Epics:** `ETD-1`, `ETD-13`, `ETD-21`, `ETD-22`<br>**Done in Jira snapshot (19):** `ETD-2`, `ETD-4`, `ETD-7`, `ETD-8`, `ETD-12`, `ETD-26`, `ETD-27`, `ETD-28`, `ETD-29`, `ETD-30`, `ETD-40`, `ETD-41`, `ETD-42`, `ETD-48`, `ETD-50`, `ETD-61`, `ETD-62`, `ETD-63`, `ETD-64`<br>**To Do in Jira snapshot (4 Stories + 4 Epics):** `ETD-56`, `ETD-65`, `ETD-71`, `ETD-73`, `ETD-1`, `ETD-13`, `ETD-21`, `ETD-22` | Initialize Spring Boot Maven project (`ETD-2`) and 4-module layered architecture (`ETD-4`); global exception handling (`ETD-7`), standardized `ApiResponse` (`ETD-8`), Git/PR rules (`ETD-12`); JWT filter & auth/login/refresh/logout/RBAC/revocation (`ETD-26`–`ETD-30`); visitor profile/preferences/status (`ETD-40`–`ETD-42`); trip budget schema/math (`ETD-48`, `ETD-50`); admin overview, user controls, booking management, admin RBAC (`ETD-56`, `ETD-61`–`ETD-63`); OpenAPI (`ETD-64`); frontend auth/profile integration (`ETD-65`); security testing (`ETD-71`); deployment & docs (`ETD-73`). | **Verified Implemented in Code:** 4-module Maven architecture (`ArchitectureDependencyTest` passes); `GlobalExceptionHandler`, `ApiResponse`/`PagedResponse`, `CONTRIBUTING.md`; `JwtTokenProvider`, `JwtAuthenticationFilter`, `AuthController`, `RefreshTokenService`, `SecurityConfig`; `VisitorProfileController`/`Service`; `AdminDashboardController`, `AdminUserController`, `AdminBookingController`, `OpenApiConfig`, `.github/workflows/ci-cd.yml`, `README.md`, `JwtSecurityIntegrationTest`, `FrontendWorkflowIntegrationTest`, `PackagePricingCalculator`.<br>**Scope Evolution Flag:** `ETD-48`/`ETD-50` 5-category trip budget tables are not present in the final MySQL schema (`V1`–`V11`), though `PackagePricingCalculator` implements deterministic `BigDecimal` pricing (`USD`/`ETB`). `ETD-73` live Render/Vercel URLs remain `[TO BE VERIFIED]`. |
| **Sosina Hailu** *(26 items)* | **Epics:** `ETD-14`, `ETD-16`, `ETD-17`, `ETD-20`<br>**Done in Jira snapshot (17 Stories + 2 Subtasks):** `ETD-3`, `ETD-6`, `ETD-10`, `ETD-24`, `ETD-31` (`ETD-74`, `ETD-75`), `ETD-32`, `ETD-33`, `ETD-36`, `ETD-38`, `ETD-39`, `ETD-43`, `ETD-44`, `ETD-45`, `ETD-49`, `ETD-57`, `ETD-59`, `ETD-60`<br>**To Do in Jira snapshot (3 Stories + 4 Epics):** `ETD-66`, `ETD-69`, `ETD-72`, `ETD-14`, `ETD-16`, `ETD-17`, `ETD-20` | Configure DB connection (`ETD-3`), Flyway (`ETD-6`), Swagger/OpenAPI (`ETD-10`); user auth migration & BCrypt (`ETD-24`); tourism catalog schema & 53-destination seed (`ETD-31`, `ETD-74`, `ETD-75`); public destination & event APIs (`ETD-32`, `ETD-33`, `ETD-36`); admin catalog CRUD (`ETD-38`, `ETD-39`); itinerary schema, CRUD, and day management (`ETD-43`–`ETD-45`); trip budget endpoints (`ETD-49`); reviews schema, public listing/stats, moderation (`ETD-57`, `ETD-59`, `ETD-60`); frontend catalog/admin integration (`ETD-66`, `ETD-69`) and regression testing (`ETD-72`). | **Verified Implemented in Code:** Flyway migrations `V1`–`V11` (including 53 destinations across 14 regions, verified by `TourismCatalogSeedIntegrationTest`); `OpenApiConfig`; `DestinationController`, `EventFestivalController`, `AdminDestinationController`, `AdminEventController`, `AdminExperienceController`, `AdminTourPackageController`, `AdminAccommodationController`; `TripController`, `TripService`, `Trip` (`dayNumber` on `TripItem`); `ReviewController`, `AdminReviewController`, `ReviewService`, `V10` (`uk_reviews_user_item`); `FrontendWorkflowIntegrationTest` & `ReviewAndBookingAvailabilityIntegrationTest`.<br>**Scope Evolution Flag:** `ETD-3` started as PostgreSQL and was later refactored to MySQL (`b9aa397`). `ETD-49` budget endpoints are not in the final REST API; `ETD-45` day management is stored via `day_number` on `trip_items` rather than a separate `trip_days` endpoint; `ETD-60` moderation uses boolean `published` toggle instead of `pending/approved/rejected`. |
| **Muluneh Babush** *(26 items)* | **Epics:** `ETD-15`, `ETD-18`, `ETD-19`<br>**Done in Jira snapshot (14 Stories + 2 Subtasks):** `ETD-5`, `ETD-9`, `ETD-11`, `ETD-23`, `ETD-25`, `ETD-34`, `ETD-35`, `ETD-37`, `ETD-46` (`ETD-76`, `ETD-77`), `ETD-47`, `ETD-51`, `ETD-52`, `ETD-67`, `ETD-68`<br>**To Do in Jira snapshot (5 Stories + 2 Subtasks + 3 Epics):** `ETD-53`, `ETD-54`, `ETD-55`, `ETD-58`, `ETD-70`, `ETD-78`, `ETD-79`, `ETD-15`, `ETD-18`, `ETD-19` | Configure env vars (`ETD-5`), validation/logging (`ETD-9`), CORS (`ETD-11`); health check (`ETD-23`); visitor registration with privilege-escalation guard (`ETD-25`); public experiences, tour packages & pricing estimate, food & culture, accommodations (`ETD-34`, `ETD-35`, `ETD-37`); itinerary stop assignment/resolver/duplicate guard/tests (`ETD-46`, `ETD-76`, `ETD-77`, `ETD-47`); favorites schema & endpoints (`ETD-51`, `ETD-52`); simulated bookings & cancellation (`ETD-53`–`ETD-55`); visitor review endpoints (`ETD-58`); E2E integration suite (`ETD-70`); frontend integrations (`ETD-67`, `ETD-68`, `ETD-78`, `ETD-79`). | **Verified Implemented in Code:** `application.yml`/`.env.example`, `CorsProperties`, `HealthController`/`HealthService`; `AuthController.register` (`RegisterRequest` without role field); `ExperienceController`, `TourPackageController` (`/{idOrSlug}/estimate`), `FoodCultureController`, `AccommodationController`; `TripService.addItem`/`removeItem` + `FavoriteCatalogRepository` resolver + `Trip.addItem` duplicate guard; `FavoriteController`/`Service` + `V6`; `BookingController`, `BookingService`, `Booking` (`ET-TR-*`/`ET-HT-*` references, `countOverlappingActiveRoomBookings`); `ReviewController` (`POST`, `DELETE`); `FrontendWorkflowIntegrationTest` & `ReviewAndBookingAvailabilityIntegrationTest`.<br>**Discrepancy / Partial Flag:** `ETD-47` supports adding/removing `TripItem` stops (`PUT /api/v1/trips/{id}` updates trip metadata; moving items across days or editing item notes has no dedicated endpoint). `ETD-58` supports submit and delete review, while viewing own reviews list or `PUT` updating a review is not exposed (`POST` throws `409 CONFLICT` on duplicate). |

### 5.5 Jira vs. Repository Reconciliation Notes

1. **Epic & Story Status Sync:** Several tickets (`ETD-53`–`ETD-56`, `ETD-58`, `ETD-65`, `ETD-66`, `ETD-69`–`ETD-73`, `ETD-78`, `ETD-79`) appear in the `To Do` column of the earlier Jira export even though corresponding commits and implementations exist in `main`. The team should update Jira statuses to `Done` and capture fresh screenshots.
2. **Iterative Architecture Refactoring:** During monorepo unification (`b9aa397` through `40ef4d9`), the backend transitioned from an early PostgreSQL single-module baseline to a 4-module MySQL Spring Boot 4.2.0 architecture, streamlining trip planning (`trips`/`trip_items`), adding Guzo Gemini AI (`TravelGuideController`), and adding image upload support (`AdminUploadController`).

### 5.6 Jira Evidence Placeholders

> **How to insert screenshots:** Save your captured `.png` images in a folder such as `docs/screenshots/` (or paste them directly in your Markdown/Word editor before exporting to PDF) and replace the placeholder blocks below with `![Caption](docs/screenshots/filename.png)`.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-5-1-jira-board.png`]**
*Caption: Figure 5.1. EthioTour Jira project board (`ETD`) showing task statuses (`Done`, `In Progress`, `To Do`).*
- **Where to capture:** Atlassian Jira -> Project **`ETD`** -> **Board** view.
- **What must be visible:** Project key `ETD`, Jira URL in browser address bar (or board header), column headers, and multiple `ETD-*` task cards with assignee avatars.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-5-2-jira-epics-backlog.png`]**
*Caption: Figure 5.2. Jira Epics (`ETD-1` through `ETD-22`) and linked Stories/Subtasks.*
- **Where to capture:** Atlassian Jira -> Project **`ETD`** -> **Backlog** or **Timeline / List** view with the Epic panel expanded.
- **What must be visible:** Epic keys (`ETD-1`, `ETD-13`–`ETD-22`), linked stories/subtasks, and progress bars.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-5-3-jira-assignees.png`]**
*Caption: Figure 5.3. Individual Jira task assignments for Mikiyas Hulualem, Sosina Hailu, and Muluneh Babush.*
- **Where to capture:** Atlassian Jira -> Project **`ETD`** -> **Issues** (or **Board** filtered by Assignee).
- **What must be visible:** Clear task ownership showing each member's assigned `ETD-*` keys and statuses.

---

## Chapter 6: Git and GitHub Collaboration

### 6.1 Repository Organization and Collaboration Rules

The project is hosted in a shared GitHub monorepo at `https://github.com/Mikiyas97/EthioTour`:

```text
EthioTour/
├── .github/
│   ├── pull_request_template.md    # Standardized PR checklist (tests, OpenAPI, Flyway, no secrets)
│   └── workflows/
│       └── ci-cd.yml               # Automated backend, frontend, and deploy workflow
├── backend/                        # Multi-module Spring Boot REST API (4 Maven modules)
├── frontend/                       # React 19 + Vite SPA client
├── CONTRIBUTING.md                 # Branching, commit message, PR, and Flyway rules
└── README.md                       # Project overview and local quick-start guide
```

### 6.2 Branching Strategy

As documented in `CONTRIBUTING.md`, the team defined a structured branching model:
- `main`: Protected production-ready branch.
- `develop`: Integration branch for completed sprint work.
- `feature/ETD-<id>-<short-name>`: Story/task branches (e.g., `feature/ETD-32-destination-listing`, `feature/ETD-35-tour-packages-and-estimate`, `feature/ETD-51-favorites-schema`, `feature/ETD-52-favorites-endpoints`).
- `fix/ETD-<id>-<short-name>`: Bug-fix branches (plus feature/chore/ci branches observed in git: `ci/github-actions-pipeline`, `docs/update-project-readmes`, `refine/admin-modules`, `chore/monorepo-docs-and-gitignore`).
- Individual developer integration branches observed in local git refs: `mikiyas`, `sosina`, `muluneh`.

#### Verified Remote & Local Branches (`git branch -a`)

- **Core branches:** `main`, `develop`, `remotes/origin/main`, `remotes/origin/develop`
- **Jira feature branches on `origin`:** `feature/ETD-32-destination-listing`, `feature/ETD-33-destination-details`, `feature/ETD-34-public-experiences`, `feature/ETD-35-tour-packages-and-estimate`, `feature/ETD-36-events-festivals-api`, `feature/ETD-37-food-culture-accommodations`, `feature/ETD-38-admin-catalog-core-crud`, `feature/ETD-38-39-admin-crud`, `feature/ETD-38-39-57-59-60-day4-admin-reviews`, `feature/ETD-43-44-45-49-itinerary-budget`, `feature/ETD-51-favorites-schema`, `feature/ETD-52-favorites-endpoints`, `feature/ETD-57-reviews-schema`
- **CI/Docs branches on `origin`:** `ci/github-actions-pipeline`, `docs/update-project-readmes`
- **Local developer & UI branches:** `mikiyas`, `sosina`, `muluneh`, `refine/admin-modules`, `feat/platform-enhancements`, `feat/admin-dashboard`, `feat/public-discovery-pages`, etc.

### 6.3 Commit Conventions

Team commits follow imperative, scoped conventions referencing Jira keys when applicable (`CONTRIBUTING.md` and `git log`):

```text
# Examples observed directly in repository history:
09a4c2d ci: add GitHub Actions CI/CD workflow for backend, frontend, and deploy
40ef4d9 docs: align backend README with MySQL multi-module setup and expand root README
b9aa397 refactor(backend): convert to 4-module Maven architecture and switch to MySQL
f23568a feat(ETD-60): implement admin review moderation
e2310a7 feat(ETD-59): add public approved reviews and statistics
609ecdc feat(ETD-57): create reviews schema and domain model
163e64b feat(ETD-34): add public experiences discovery and detail endpoints
```

### 6.4 Pull Request Workflow, Code Reviews, and Merge Conflict Resolution

Every pull request uses `.github/pull_request_template.md`, requiring contributors to verify:
1. `./mvnw test` / `./mvnw.cmd test` passes locally.
2. `ArchitectureDependencyTest` passes.
3. OpenAPI / Swagger annotations reflect endpoint/DTO changes.
4. Flyway `V<n>__*.sql` versions are strictly monotonic and collision-free against `develop`.
5. No `.env` files, passwords, API keys, or `JWT_SECRET` values are committed.
6. Peer review before merging.

#### Typical Git Commands Used by the Team

```bash
# Sync develop and create a Jira-linked feature branch
git checkout develop
git pull origin develop
git checkout -b feature/ETD-35-tour-packages-and-estimate

# Stage, commit incrementally, and push
git status
git add .
git commit -m "feat(ETD-35): implement tour package listing and pricing estimate"
git push -u origin feature/ETD-35-tour-packages-and-estimate

# Resolve merge conflicts when updating a feature branch with develop/main
git fetch origin
git merge origin/main
# Edit conflicted files (e.g., Flyway migration version or shared DTO), then:
git add .
git commit -m "chore: resolve merge conflicts with main"
git push
```

Verified merge commits in `git log --merges` include:

| Merge Commit | Date | Author | Action / Pull Request |
| :--- | :--- | :--- | :--- |
| `e9868de` | 2026-12-21 | Mikiyas | `Merge pull request #6 from Mikiyas97/ci/github-actions-pipeline` |
| `7f0ff0a` | 2026-12-20 | `mikiyas97` | `Merge Mikiyas Hulualem Jira history into main` |
| `b9f741d` | 2026-12-20 | `muluneh819-dotcom` | `Merge Muluneh Babush Jira history into main` |
| `b32d894` | 2026-12-20 | `sosihailu2112-oss` | `Merge Sosina Hailu Jira history into main` |
| `44aa61a` | 2026-12-20 | `mikiyas97` | `Merge refine/admin-modules into main` |
| `90eb974` | 2026-12-19 | `mikiyas97` | `Merge latest backend main (ETD-32..39, ETD-51..52) into monorepo main` |
| `1277b36` | 2026-12-19 | `mikiyas97` | `Merge remote-tracking branch 'origin/feature/ETD-52-favorites-endpoints' into main` |
| `30ffbe8` | 2026-12-19 | `mikiyas97` | `Merge remote-tracking branch 'origin/feature/ETD-38-39-admin-crud' into main` |
| `6c4bdb4` | 2026-12-19 | `mikiyas97` | `Merge remote-tracking branch 'origin/feature/ETD-37-food-culture-accommodations' into main` |
| `bcd41e5` | 2026-12-19 | `mikiyas97` | `Merge remote-tracking branch 'origin/feature/ETD-36-events-festivals-api' into main` |
| `d097163` | 2026-12-19 | `mikiyas97` | `Merge remote-tracking branch 'origin/feature/ETD-35-tour-packages-and-estimate' into main` |
| `8ba2922` | — | `mikiyas97` | `Merge pull request #5 from Mikiyas97/feature/ETD-51-favorites-schema` |

### 6.5 Verifiable GitHub Activity and Individual Contributions

Output of `git shortlog -sn --all` (all commits across all branches) and `git shortlog -sn --no-merges --all` (non-merge commits):

| Team Member | Git Author Alias(es) | Non-Merge Commits | Total Commits (incl. Merges) | Key Verified Backend Areas Touched in Git |
| :--- | :--- | :---: | :---: | :--- |
| **Mikiyas Hulualem** | `mikiyas97` (99), `Mikiyas` (1) | **100** | **151** | Multi-module Maven refactor, MySQL switch, JWT/Security, Profile, Admin APIs, Guzo AI timeouts/markdown, CI/CD workflow, READMEs |
| **Muluneh Babush** | `muluneh819-dotcom` (27), `Muluneh` (13) | **40** | **41** | Env/Validation/CORS/Health, Registration, Experiences, Tour Packages & Estimator, Food/Hotels, Itinerary Resolver/Duplicate Guard, Favorites, Bookings, E2E tests |
| **Sosina Hailu** | `sosihailu2112-oss` (27), `Sosina_H` (14) | **41** | **42** | DB config, Flyway migrations & 53-destination seed, Destinations/Events APIs, Admin Catalog CRUD, Trip CRUD, Reviews & Moderation, Regression tests |

*(Note: Multiple Git author identities appear per developer because commits were authored across local CLI environments and GitHub web/PR merges.)*

### 6.6 Git and GitHub Evidence Placeholders

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-6-1-github-repo.png`]**
*Caption: Figure 6.1. EthioTour GitHub repository overview (`https://github.com/Mikiyas97/EthioTour`).*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour` -> top-level Code tab showing `backend/`, `frontend/`, `.github/`, `CONTRIBUTING.md`, `README.md`, and latest commit banner.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-6-2-github-branches.png`]**
*Caption: Figure 6.2. Active and merged branches on GitHub.*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour/branches` -> showing `main`, `develop`, `ci/github-actions-pipeline`, and `feature/ETD-*` branches.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-6-3-github-commits.png`]**
*Caption: Figure 6.3. Progressive commit history across team members on `main`.*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour/commits/main` -> showing incremental `ETD-*` commit messages and contributor avatars.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-6-4-github-prs.png`]**
*Caption: Figure 6.4. Pull requests (`#5`, `#6`) and peer review checklist/merges on GitHub.*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour/pulls?q=is%3Apr+is%3Aclosed` -> capture closed PR list plus one opened PR (e.g., PR `#6`) showing automated checks and merge status.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-6-5-github-contributors.png`]**
*Caption: Figure 6.5. Individual contributor commit activity on GitHub Insights.*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour/graphs/contributors` -> showing commit activity cards for all team members.

---

## Chapter 7: System Implementation

### 7.1 Module 1: Foundation, Standardized Envelopes, and Global Exception Handling

- **Purpose:** Provide consistent API responses, safe diagnostic readiness checks, and uniform error translation without leaking stack traces.
- **Key Source Files:**
  - `backend/controller/src/main/java/com/ethiotour/backend/dto/response/ApiResponse.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/dto/response/PagedResponse.java`
  - `backend/domain/src/main/java/com/ethiotour/backend/domain/exception/DomainException.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/exception/GlobalExceptionHandler.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/controller/HealthController.java`
  - `backend/service/src/main/java/com/ethiotour/backend/service/HealthService.java`
- **Technical Implementation:**
  - `HealthController` (`GET /api/v1/health`) delegates to `HealthService.checkHealth()`, which checks database connectivity via `DatabaseHealthRepository` (`JpaDatabaseHealthRepository`) and returns HTTP `200 OK` (`UP`) or `503 SERVICE_UNAVAILABLE` (`DOWN`).
  - `GlobalExceptionHandler` intercepts `DomainException`, Jakarta Bean Validation errors (`MethodArgumentNotValidException`, `ConstraintViolationException`), malformed JSON, type mismatches, Spring Security exceptions, missing routes, and unexpected exceptions, mapping them to `ApiResponse.error(...)` with `DomainErrorCode`.

### 7.2 Module 2: Authentication, JWT Lifecycle, and Security Filtering

- **Purpose:** Protect visitor and admin endpoints via stateless JWTs while supporting secure registration, refresh-token rotation, logout invalidation, and account deactivation enforcement.
- **Key Source Files:**
  - `backend/controller/src/main/java/com/ethiotour/backend/config/SecurityConfig.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/security/JwtTokenProvider.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/security/JwtAuthenticationFilter.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/security/CustomUserDetailsService.java`
  - `backend/controller/src/main/java/com/ethiotour/backend/controller/AuthController.java`
  - `backend/service/src/main/java/com/ethiotour/backend/service/AuthService.java`
  - `backend/service/src/main/java/com/ethiotour/backend/service/RefreshTokenService.java`
- **Technical Implementation:**
  - **Privilege-Escalation Guard:** `RegisterRequest` omits any `role` field; `AuthService.registerVisitor(...)` calls `User.registerVisitor(...)`, hardcoding `Role.VISITOR` and `AccountStatus.ACTIVE`, normalizing email, encoding passwords with `BCryptPasswordEncoder`, and initializing a default `VisitorProfile`.
  - **Login Security:** `AuthService.login(...)` verifies BCrypt password match *before* checking `user.isActive()`, preventing account-status enumeration on wrong passwords (`401` on wrong password vs. `403` on valid credentials for a deactivated account).
  - **JWT Signing & Filter:** `JwtTokenProvider` validates `JWT_SECRET` (`>= 32` bytes), signs tokens with `subject = user.getId()`, `email`, and `role` claims. `JwtAuthenticationFilter` parses the Bearer token and loads the user from the database via `CustomUserDetailsService.loadUserById(...)`, rejecting deactivated users immediately even if an unexpired JWT is presented.
  - **Opaque Refresh-Token Rotation:** `RefreshTokenService` generates 48-byte `SecureRandom` Base64URL tokens, stores only their `SHA-256` hex hash in `refresh_tokens`, revokes the consumed token upon `POST /api/v1/auth/refresh`, and revokes all user tokens on password change or account deactivation.

### 7.3 Module 3: Visitor Profile and Preferences

- **Purpose:** Allow authenticated users to view and edit personal contact metadata, currency (`USD` or `ETB`), travel style, travel interests, and self-deactivate their account.
- **Key Source Files:**
  - `backend/controller/src/main/java/com/ethiotour/backend/controller/VisitorProfileController.java`
  - `backend/service/src/main/java/com/ethiotour/backend/service/VisitorProfileService.java`
  - `backend/domain/src/main/java/com/ethiotour/backend/domain/model/VisitorProfile.java`
- **Technical Implementation:**
  - `VisitorProfileService.getOrInitialize(user)` lazily creates a default `VisitorProfile` if none exists (`preferredCurrency = USD`, `country = Ethiopia`).
  - `PATCH /api/v1/profile/status` enforces that self-service status updates only permit `AccountStatus.DEACTIVATED` (`422 BUSINESS_RULE_VIOLATION` otherwise), delegating to `UserAccountService.deactivateAccount(...)` which also revokes all active refresh tokens.

### 7.4 Module 4: Public & Admin Tourism Catalog, Pricing, and Image Uploads

- **Purpose:** Serve public discovery APIs across Ethiopia's regions and tourism categories, calculate deterministic tour pricing, and enable admins to manage catalog entries and upload images.
- **Key Source Files:**
  - Public Controllers: `DestinationController`, `ExperienceController`, `TourPackageController`, `EventFestivalController`, `FoodCultureController`, `AccommodationController`, `RegionController`, `SiteContentController`
  - Admin Controllers: `AdminDestinationController`, `AdminExperienceController`, `AdminTourPackageController`, `AdminEventController`, `AdminAccommodationController`, `AdminUploadController`
  - Shared Helpers: `CatalogQuerySupport.java`, `CatalogSpecifications.java`, `PackagePricingCalculator.java`, `WebMvcConfig.java`, `StorageProperties.java`
- **Technical Implementation:**
  - **UUID-or-Slug Lookup:** `CatalogQuerySupport.resolveByIdOrSlug(...)` attempts `UUID.fromString(...)` first and falls back to case-insensitive slug lookup (`404 NOT_FOUND` if absent).
  - **Allowlisted Sorting & JPA Specifications:** Each catalog service passes an explicit `ALLOWED_SORT_FIELDS` map to `CatalogQuerySupport.buildPageable(...)`, rejecting arbitrary column names with `400 VALIDATION_ERROR`. `CatalogSpecifications` constructs dynamic predicates for keyword search (`q`), `region`, `category`, `published = true` (on public endpoints), and entity-specific filters (`durationDays`, `eventMonth`, `accommodationType`, `priceTier`, `destinationId`).
  - **Deterministic Tour Estimation:** `GET /api/v1/packages/{idOrSlug}/estimate` uses `PackagePricingCalculator.calculate(...)` with `DEFAULT_USD_TO_ETB_RATE = 125.00`, scale `2`, and `RoundingMode.HALF_UP`.
  - **Image Upload Pipeline:** `POST /api/v1/admin/uploads/images` checks non-empty file, `<= 5 MB`, MIME allowlist (`image/jpeg`, `image/png`, `image/webp`, `image/gif`), **binary magic-byte signatures** (`matchesImageMagic`), generates a UUID filename, guards against path traversal, writes to `StorageProperties.resolveUploadPath()`, and returns `/uploads/images/<uuid>.<ext>` served by `WebMvcConfig`.

### 7.5 Module 5: Favorites and Trip Itinerary Management

- **Purpose:** Enable travelers to bookmark catalog items and organize multi-day trip itineraries.
- **Key Source Files:**
  - `FavoriteController.java`, `FavoriteService.java`, `Favorite.java`, `JpaFavoriteCatalogRepository.java`
  - `TripController.java`, `TripService.java`, `Trip.java`, `TripItem.java`
- **Technical Implementation:**
  - **Favorites:** Supports `DESTINATION`, `EXPERIENCE`, `TOUR_PACKAGE`, and `ACCOMMODATION`. Verifies target existence via `FavoriteCatalogRepository.findSummary(...)`, snapshots catalog metadata JSON, prevents duplicates via `existsByVisitorIdAndContentTypeAndContentId(...)` (`409 CONFLICT`) and DB constraint `uk_favorites_visitor_content`, offers `POST /api/v1/favorites/toggle`, and enforces ownership (`403 FORBIDDEN`) on `DELETE /api/v1/favorites/{id}`.
  - **Trips:** `Trip` validates `endDate >= startDate` and prevents duplicate stops (`(contentType, itemId)`) per trip. Both `FavoriteService` and `TripService` batch-resolve item titles, regions, slugs, and images using `findSummariesBatch(...)` to avoid N+1 database queries.

### 7.6 Module 6: Simulated Bookings and Room Availability Validation

- **Purpose:** Allow visitors to submit and cancel simulated tour or hotel bookings while enforcing room inventory limits across overlapping dates and allowing admins to update booking statuses.
- **Key Source Files:**
  - `BookingController.java`, `AdminBookingController.java`, `BookingService.java`, `Booking.java`, `JpaBookingRepository.java`
- **Technical Implementation:**
  - **Tour Bookings (`POST /api/v1/bookings/tours`):** Validates `1 <= travelers <= 50`, multiplies `tour.effectivePricePerPersonEtb()` by `travelers`, and generates `ET-TR-XXXX` reference codes.
  - **Hotel Bookings (`POST /api/v1/bookings/hotels`):** Validates `checkOut > checkIn` and `1 <= guests <= 20`. Resolves selected `HotelRoom` (or first room / nightly rate fallback) and executes `bookingRepository.countOverlappingActiveRoomBookings(hotelId, roomId, checkIn, checkOut)`. If overlapping active bookings `>= selectedRoom.availableCount()`, returns `409 CONFLICT` (*"All rooms of this type are booked for the selected dates"*). Computes `nights * nightlyEtb` and generates `ET-HT-XXXX`.
  - **Ownership & Cancellation:** `Booking.cancelByOwner(userId)` verifies owner match (`403 FORBIDDEN`) and restricts cancellation to `PENDING` or `CONFIRMED` statuses (`422 BUSINESS_RULE_VIOLATION` otherwise).

### 7.7 Module 7: Traveler Reviews and Moderation

- **Purpose:** Collect authenticated traveler ratings (`1`–`5`) and comments on catalog items while preventing duplicate reviews and enabling admin moderation.
- **Key Source Files:**
  - `ReviewController.java`, `AdminReviewController.java`, `ReviewService.java`, `Review.java`
- **Technical Implementation:**
  - `GET /api/v1/reviews?contentType=...&contentId=...` returns published reviews, total `reviewCount`, and rounded 1-decimal `averageRating`.
  - `POST /api/v1/reviews` verifies active account and catalog item existence, enforces one review per user per item (`409 CONFLICT` + `uk_reviews_user_item`), and stores the author's `fullName`.
  - `DELETE /api/v1/reviews/{id}` permits deletion by the review author or any `ROLE_ADMIN`. `PATCH /api/v1/admin/reviews/{id}/publish` toggles public visibility.

### 7.8 Module 8: Guzo AI Travel Guide (Gemini Integration)

- **Purpose:** Provide Ethiopia-specific travel advice grounded in EthioTour's catalog and travel guide sections.
- **Key Source Files:**
  - `TravelGuideController.java`, `TravelGuideService.java`, `GeminiTravelGuideClient.java`, `GeminiProperties.java`
- **Technical Implementation:**
  - `GET /api/v1/travel-guide` returns the 4 ordered `travel_guide_sections`.
  - `POST /api/v1/travel-guide/ask` builds a context summary from catalog data + guide sections and sends conversation history + user question to `GeminiTravelGuideClient`.
  - `GeminiTravelGuideClient` uses Spring `RestClient` with 6-second connect and 15-second read timeouts, sends `x-goog-api-key` header, tries `gemini-flash-latest` then `gemini-flash-lite-latest`, and returns a grounded fallback reply (`fallbackUsed: true`) if `GEMINI_API_KEY` is blank or the remote API fails.

### 7.9 Module 9: Admin Dashboard KPIs and User Management

- **Purpose:** Provide administrators with real-time operational metrics and user lifecycle governance.
- **Key Source Files:**
  - `AdminDashboardController.java`, `AdminDashboardService.java`, `AdminUserController.java`, `UserAccountService.java`, `SiteContentController.java`
- **Technical Implementation:**
  - `GET /api/v1/admin/overview` aggregates `totalDestinations`, `activeTours` (published), `hotelsListed`, `registeredUsers`, `pendingBookings`, `confirmedBookings`, `confirmedVolumeEtb`, and the 6 most recent bookings.
  - `AdminUserController` lists paginated users enriched with profile phone/country and booking counts (`countBookingsByUserIds`), inspects a user's bookings, and activates/deactivates accounts—preventing an active admin from deactivating their own account (`422 BUSINESS_RULE_VIOLATION`) and revoking all refresh tokens upon deactivation.

### 7.10 Complete Verified REST API Endpoint Reference

#### A. Health, Authentication & Profile Endpoints

| HTTP Method | Endpoint | Description | Authentication | Expected Response |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/health` | Check API & database readiness | Public | `200 OK` (`ApiResponse<HealthStatusResponse>`) or `503` |
| `GET` | `/actuator/health` | Spring Boot Actuator health probe | Public | `200 OK` (`{"status":"UP"}`) |
| `POST` | `/api/v1/auth/register` | Register active `VISITOR` account | Public | `201 Created` (`UserSummaryResponse`) / `400`, `409` |
| `POST` | `/api/v1/auth/login` | Authenticate user & issue JWT + refresh token | Public | `200 OK` (`AuthTokenResponse`) / `401`, `403` |
| `POST` | `/api/v1/auth/refresh` | Rotate refresh token & issue new token pair | Public (valid refresh token) | `200 OK` (`AuthTokenResponse`) / `401` |
| `POST` | `/api/v1/auth/logout` | Revoke refresh token | Public (refresh token) | `200 OK` (`ApiResponse<Void>`) |
| `GET` | `/api/v1/auth/me` | Get current authenticated user summary | Bearer JWT (`VISITOR`/`ADMIN`) | `200 OK` (`UserSummaryResponse`) / `401` |
| `POST` | `/api/v1/auth/change-password` | Update password & revoke refresh tokens | Bearer JWT (`VISITOR`/`ADMIN`) | `200 OK` / `401`, `403` |
| `GET` | `/api/v1/profile` | Retrieve/initialize visitor profile | Bearer JWT | `200 OK` (`VisitorProfileResponse`) |
| `PUT` | `/api/v1/profile` | Update display name, phone, country, bio | Bearer JWT | `200 OK` (`VisitorProfileResponse`) |
| `PATCH` | `/api/v1/profile/preferences` | Update currency (`USD`/`ETB`), style, interests | Bearer JWT | `200 OK` (`VisitorProfileResponse`) |
| `PATCH` | `/api/v1/profile/status` | Self-deactivate account (`DEACTIVATED`) | Bearer JWT | `200 OK` (`UserSummaryResponse`) / `422` |

#### B. Public Tourism Discovery, Reviews & Travel Guide Endpoints

| HTTP Method | Endpoint | Description | Authentication | Expected Response |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/destinations` | List published destinations (`q`, `region`, `category`, `page`, `size`, `sort`) | Public | `200 OK` (`PagedResponse<DestinationSummaryDto>`) |
| `GET` | `/api/v1/destinations/{idOrSlug}` | Get destination detail by UUID or slug | Public | `200 OK` (`DestinationDetailDto`) / `404` |
| `GET` | `/api/v1/experiences` | List published experiences (`q`, `category`, `region`, `destinationId`) | Public | `200 OK` (`PagedResponse<ExperienceResponse>`) |
| `GET` | `/api/v1/experiences/{idOrSlug}` | Get experience detail by UUID or slug | Public | `200 OK` (`ExperienceResponse`) / `404` |
| `GET` | `/api/v1/packages` *(alias `/api/v1/tours`)* | List published tour packages (`q`, `duration`/`durationDays`, `category`, `region`) | Public | `200 OK` (`PagedResponse<TourPackageResponse>`) |
| `GET` | `/api/v1/packages/{idOrSlug}` *(alias `/api/v1/tours/{idOrSlug}`)* | Get tour package detail & itinerary days | Public | `200 OK` (`TourPackageResponse`) / `404` |
| `GET` | `/api/v1/packages/{idOrSlug}/estimate` *(alias `/api/v1/tours/...`)* | Deterministic pricing estimate (`travelers`, `currency`) | Public | `200 OK` (`PackageEstimateResponse`) / `400`, `404` |
| `GET` | `/api/v1/events` | List events & festivals (`q`, `region`, `month`/`eventMonth`) | Public | `200 OK` (`PagedResponse<EventFestivalSummaryDto>`) |
| `GET` | `/api/v1/events/{idOrSlug}` | Get event/festival detail by UUID or slug | Public | `200 OK` (`EventFestivalDetailDto`) / `404` |
| `GET` | `/api/v1/food-culture` | List food & cultural heritage items | Public | `200 OK` (`PagedResponse<FoodCultureResponse>`) |
| `GET` | `/api/v1/food-culture/{idOrSlug}` | Get food/culture detail by UUID or slug | Public | `200 OK` (`FoodCultureResponse`) / `404` |
| `GET` | `/api/v1/accommodations` | List published hotels & lodges (`q`, `region`, `type`, `priceTier`) | Public | `200 OK` (`PagedResponse<AccommodationResponse>`) |
| `GET` | `/api/v1/accommodations/{idOrSlug}` | Get accommodation & rooms by UUID or slug | Public | `200 OK` (`AccommodationResponse`) / `404` |
| `GET` | `/api/v1/regions` | List all 11 Ethiopian regions | Public | `200 OK` (`List<RegionResponse>`) |
| `GET` | `/api/v1/regions/{idOrSlug}` | Get region detail by UUID or slug | Public | `200 OK` (`RegionResponse`) / `404` |
| `GET` | `/api/v1/site-content` | Get homepage hero, featured IDs, and promo banner | Public | `200 OK` (`SiteContentResponse`) |
| `GET` | `/api/v1/travel-guide` | List ordered travel guide reference sections | Public | `200 OK` (`List<TravelGuideSectionResponse>`) |
| `POST` | `/api/v1/travel-guide/ask` | Ask Gemini-powered Guzo assistant (`question`, `history`) | Public | `200 OK` (`TravelGuideAskResponse`) |
| `GET` | `/api/v1/reviews` | List published reviews & stats (`contentType`, `contentId`) | Public | `200 OK` (`ItemReviewsResponse`) |

#### C. Authenticated Visitor Workspace Endpoints (`Bearer JWT`)

| HTTP Method | Endpoint | Description | Authentication | Expected Response |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/favorites` | Add favorite (`contentType`, `contentId`, optional metadata/notes) | Bearer JWT | `201 Created` (`FavoriteResponse`) / `404`, `409` |
| `POST` | `/api/v1/favorites/toggle` | Add or remove favorite in one call | Bearer JWT | `200 OK` (`ToggleFavoriteResponse`) |
| `GET` | `/api/v1/favorites` | List own favorites (optional `contentType`, paginated) | Bearer JWT | `200 OK` (`PagedResponse<FavoriteResponse>`) |
| `DELETE` | `/api/v1/favorites/{id}` | Delete own favorite by UUID | Bearer JWT | `200 OK` / `403`, `404` |
| `GET` | `/api/v1/trips` | List authenticated user's trip itineraries | Bearer JWT | `200 OK` (`List<TripResponse>`) |
| `POST` | `/api/v1/trips` | Create a trip (`title`, `startDate`, `endDate`, `notes`) | Bearer JWT | `201 Created` (`TripResponse`) / `400` |
| `GET` | `/api/v1/trips/{id}` | Get owned trip details | Bearer JWT | `200 OK` (`TripResponse`) / `403`, `404` |
| `PUT` | `/api/v1/trips/{id}` | Update owned trip details | Bearer JWT | `200 OK` (`TripResponse`) / `400`, `403`, `404` |
| `DELETE` | `/api/v1/trips/{id}` | Delete owned trip | Bearer JWT | `200 OK` / `403`, `404` |
| `POST` | `/api/v1/trips/{id}/items` | Add catalog stop (`contentType`, `itemId`, `dayNumber`) | Bearer JWT | `201 Created` (`TripResponse`) / `404`, `409` |
| `DELETE` | `/api/v1/trips/{id}/items/{itemId}` | Remove stop from owned trip | Bearer JWT | `200 OK` (`TripResponse`) / `403`, `404` |
| `POST` | `/api/v1/bookings/tours` | Create simulated tour booking | Bearer JWT | `201 Created` (`BookingResponse`) / `400`, `404` |
| `POST` | `/api/v1/bookings/hotels` | Create simulated hotel booking with overlap check | Bearer JWT | `201 Created` (`BookingResponse`) / `400`, `404`, `409` |
| `GET` | `/api/v1/bookings` | List own bookings (optional `type`, paginated) | Bearer JWT | `200 OK` (`PagedResponse<BookingResponse>`) |
| `GET` | `/api/v1/bookings/{id}` | Get own booking detail | Bearer JWT | `200 OK` (`BookingResponse`) / `403`, `404` |
| `PATCH` | `/api/v1/bookings/{id}/cancel` | Cancel own `PENDING` or `CONFIRMED` booking | Bearer JWT | `200 OK` (`BookingResponse`) / `403`, `422` |
| `POST` | `/api/v1/reviews` | Submit review (`contentType`, `contentId`, `rating` 1–5, `comment`) | Bearer JWT | `201 Created` (`ReviewResponse`) / `404`, `409` |
| `DELETE` | `/api/v1/reviews/{id}` | Delete own review (or any review if `ADMIN`) | Bearer JWT | `200 OK` / `403`, `404` |

#### D. Administrator Endpoints (`Bearer JWT` + `ROLE_ADMIN`)

| HTTP Method | Endpoint | Description | Authentication | Expected Response |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/admin/overview` | Dashboard KPIs & 6 recent bookings | `ADMIN` | `200 OK` (`AdminDashboardOverviewResponse`) / `401`, `403` |
| `POST` / `GET` / `GET /{id}` / `PUT /{id}` / `PATCH /{id}/publish` / `DELETE /{id}` | `/api/v1/admin/destinations` | Full destination CRUD + visibility toggle | `ADMIN` | `201` / `200 OK` (`DestinationDetailDto` / `PagedResponse`) |
| `POST` / `GET` / `GET /{id}` / `PUT /{id}` / `PATCH /{id}/publish` / `DELETE /{id}` | `/api/v1/admin/experiences` | Full experience CRUD + visibility toggle | `ADMIN` | `201` / `200 OK` (`ExperienceResponse` / `PagedResponse`) |
| `POST` / `GET` / `GET /{id}` / `PUT /{id}` / `PATCH /{id}/publish` / `DELETE /{id}` | `/api/v1/admin/packages` *(alias `/api/v1/admin/tours`)* | Full tour package CRUD + itinerary days + publish toggle | `ADMIN` | `201` / `200 OK` (`TourPackageResponse` / `PagedResponse`) |
| `POST` / `GET` / `GET /{id}` / `PUT /{id}` / `PATCH /{id}/publish` / `DELETE /{id}` | `/api/v1/admin/accommodations` *(alias `/api/v1/admin/hotels`)* | Full accommodation & rooms CRUD + publish toggle | `ADMIN` | `201` / `200 OK` (`AccommodationResponse` / `PagedResponse`) |
| `POST` / `GET` / `GET /{id}` / `PUT /{id}` / `DELETE /{id}` | `/api/v1/admin/events` | Full event & festival CRUD | `ADMIN` | `201` / `200 OK` (`EventFestivalDetailDto` / `PagedResponse`) |
| `POST` | `/api/v1/admin/uploads/images` | Upload JPEG/PNG/WEBP/GIF image (`multipart/form-data`, max 5 MB) | `ADMIN` | `201 Created` (`{ url, fileName }`) / `400` |
| `GET` / `GET /{id}` / `PATCH /{id}/status` | `/api/v1/admin/bookings` | Filter all bookings & transition `BookingStatus` | `ADMIN` | `200 OK` (`PagedResponse<BookingResponse>` / `BookingResponse`) |
| `GET` / `PATCH /{id}/publish` / `DELETE /{id}` | `/api/v1/admin/reviews` | List all reviews, publish/hide, or delete | `ADMIN` | `200 OK` (`PagedResponse<ReviewResponse>` / `ReviewResponse`) |
| `GET` / `GET /{id}/bookings` / `PATCH /{id}/status` | `/api/v1/admin/users` | List users with booking counts, view user bookings, activate/deactivate | `ADMIN` | `200 OK` (`AdminUserResponse` / `BookingResponse` / `UserSummaryResponse`) |
| `PUT` | `/api/v1/admin/site-content` | Update homepage hero, featured IDs, and promo banner | `ADMIN` | `200 OK` (`SiteContentResponse`) |

### 7.11 Sample API Requests and Responses

#### Example 1: Visitor Login (`POST /api/v1/auth/login`)

*Request:*
```json
{
  "email": "traveler@ethiotour.demo",
  "password": "demo123"
}
```

*Response (`200 OK`):*
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "accessToken": "<eyJhbGciOiJIUzI1NiJ9...>",
    "refreshToken": "<48-byte-base64url-opaque-token>",
    "tokenType": "Bearer",
    "expiresInSeconds": 900,
    "user": {
      "id": "00000000-0000-0000-0099-000000000001",
      "email": "traveler@ethiotour.demo",
      "fullName": "Abebe Bikila Jr.",
      "role": "VISITOR",
      "status": "ACTIVE"
    }
  },
  "timestamp": "2026-12-21T09:00:00Z"
}
```

#### Example 2: Simulated Tour Booking (`POST /api/v1/bookings/tours`)

*Request (with `Authorization: Bearer <accessToken>`):*
```json
{
  "tourPackageId": "00000000-0000-0000-0003-000000000001",
  "travelDate": "2027-03-10",
  "travelers": 2
}
```

*Response (`201 Created` — verified in `FrontendWorkflowIntegrationTest`):*
```json
{
  "success": true,
  "message": "Tour booking request submitted",
  "data": {
    "id": "generated-uuid",
    "referenceCode": "ET-TR-4821",
    "type": "TOUR",
    "userId": "00000000-0000-0000-0099-000000000001",
    "itemId": "00000000-0000-0000-0003-000000000001",
    "itemTitle": "Northern Historic Circuit (7 Days)",
    "status": "PENDING",
    "totalPriceEtb": 97000.00,
    "contactInfo": {
      "name": "Abebe Bikila Jr.",
      "email": "traveler@ethiotour.demo",
      "phone": null
    },
    "tourDetails": {
      "travelDate": "2027-03-10",
      "travelers": 2,
      "notes": null
    }
  },
  "timestamp": "2026-12-21T09:00:00Z"
}
```

#### Implementation Evidence Placeholders

**[SCREENSHOT REQUIRED: Swagger UI (`/swagger-ui.html`) showing EthioTour Backend API endpoints]**
*Caption: Figure 7.1. Interactive OpenAPI / Swagger UI documentation for the EthioTour backend.*
- **How to capture:** Run `.\mvnw.cmd -pl controller spring-boot:run` -> open `http://localhost:8080/swagger-ui.html` -> expand controller groups (`Authentication`, `Destinations`, `Bookings`, `Admin Dashboard`).

**[SCREENSHOT REQUIRED: Postman / API Client showing authenticated API response (`200 OK` or `201 Created`)]**
*Caption: Figure 7.2. Verified REST API call in Postman showing JWT Bearer authorization and `ApiResponse` JSON.*
- **How to capture:** Open Postman -> send `POST /api/v1/auth/login`, copy `accessToken`, then send `GET /api/v1/admin/overview` or `POST /api/v1/bookings/tours` -> capture request headers and JSON response body.

---

## Chapter 8: Software Testing

### 8.1 Testing Objectives and Strategy

The EthioTour testing strategy verifies correctness across every architectural layer:
1. **Unit & Domain Rule Testing:** Validate `Booking`, `Trip`, `PackagePricingCalculator`, `SystemHealth`, `JwtTokenProvider`, `ApiResponse`, `GlobalExceptionHandler`, and `HealthService` in isolation without database overhead.
2. **Architecture Boundary Testing:** Enforce multi-module decoupling (`ArchitectureDependencyTest`) so `domain`, `service`, `repository`, `controller`, and `security` never violate layer import rules.
3. **Repository & Flyway Migration Testing:** Execute Flyway `V1`–`V11` against H2 (`MODE=MySQL`) and verify unique constraints, seed counts (53 destinations across 14 regions), and batch queries (`@SpringBootTest`).
4. **Controller & End-to-End API Integration Testing:** Exercise real HTTP routing, Spring Security filter chain, JWT/RBAC authorization, validation, JSON serialization, and database persistence via `MockMvc` (`@AutoConfigureMockMvc`).
5. **Client Build & Static Lint Verification (CI Interface):** Run `oxlint` and `vite build` on `frontend/` as enforced by `.github/workflows/ci-cd.yml`.
6. **Manual & Postman Testing:** `[TO BE VERIFIED WITH TEAM EVIDENCE]` Manual API verification via Postman / Swagger UI against the running backend + MySQL instance.

### 8.2 Automated Backend Test Architecture & How Tools Are Used

The backend testing stack combines **Maven Surefire**, **JUnit 5 (`junit-jupiter`)**, **AssertJ**, **Mockito**, **Spring Boot Test**, **Spring Security Test**, **MockMvc**, and **Jayway JsonPath**, configured via `application-test.yml` (`jdbc:h2:mem:ethiotour_test;MODE=MySQL;DB_CLOSE_DELAY=-1`, Flyway enabled, `ddl-auto: validate`).

#### How Each Testing Tool Is Executed

1. **Full Automated Backend Suite (`./mvnw.cmd test` / `./mvnw test`):**
   - Runs all unit, repository, architecture, security, and MockMvc HTTP integration tests across `domain`, `service`, `repository`, and `controller`, generating Surefire XML reports in `backend/**/target/surefire-reports/*.xml`.
   - Single-class targeted run during debugging: `./mvnw.cmd -pl controller -Dtest=AuthControllerIntegrationTest test`.
2. **Interactive API Testing with Swagger UI & Postman:**
   - Start backend locally (`./mvnw.cmd -pl controller spring-boot:run`), open `http://localhost:8080/swagger-ui.html`, or import endpoints into **Postman**:
     1. Send `GET /api/v1/health` -> verify `status: UP`.
     2. Send `POST /api/v1/auth/login` with `traveler@ethiotour.demo` / `demo123` -> copy `data.accessToken`.
     3. In Postman **Authorization -> Bearer Token**, paste the JWT and test `/api/v1/profile`, `/api/v1/favorites/toggle`, `/api/v1/trips`, and `/api/v1/bookings/tours`.
     4. Login as `admin@ethiotour.demo` / `admin123` and verify `/api/v1/admin/overview` (`200 OK`) vs. visitor token (`403 FORBIDDEN`).
3. **Frontend Static Linting & Build Check (`oxlint` + `vite build`):**
   - Run `npm run lint` and `npm run build` inside `frontend/` (mirrors the `frontend-ci` GitHub Actions job).

### 8.3 Verified Automated Test Execution Results

The full Maven multi-module test suite was executed locally on **December 21, 2026** (`cd backend; ./mvnw.cmd test`), producing **`BUILD SUCCESS`** with **86 tests run, 0 failures, 0 errors, and 0 skipped** in **02:03 min**:

| Maven Module | Test Classes Run | Tests Run | Failures | Errors | Skipped | Module Duration |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| `com.ethiotour:domain` | 4 | **11** | 0 | 0 | 0 | 3.870 s |
| `com.ethiotour:service` | 1 | **1** | 0 | 0 | 0 | 12.009 s |
| `com.ethiotour:repository` | 3 | **6** | 0 | 0 | 0 | 37.687 s |
| `com.ethiotour:controller` | 22 | **68** | 0 | 0 | 0 | 01:08 min |
| **Total Backend Reactor** | **30** | **86** | **0** | **0** | **0** | **02:03 min** |

#### Breakdown by Test Class (Verified Surefire Reports)

- **`domain` (11 tests):** `BookingTest` (3), `TripTest` (1), `PackagePricingCalculatorTest` (4), `SystemHealthTest` (3).
- **`service` (1 test):** `HealthServiceTest` (1).
- **`repository` (6 tests):** `FavoriteRepositoryIntegrationTest` (3), `TourismCatalogSeedIntegrationTest` (1), `UserRepositoryIntegrationTest` (2).
- **`controller` (68 tests):** `ArchitectureDependencyTest` (5), `BackendApplicationTests` (1), `AccommodationControllerIntegrationTest` (2), `AdminDestinationControllerIntegrationTest` (3), `AdminEventControllerIntegrationTest` (3), `AdminUploadIntegrationTest` (1), `AuthControllerIntegrationTest` (5), `DestinationControllerIntegrationTest` (8), `EventFestivalControllerIntegrationTest` (5), `ExperienceControllerIntegrationTest` (5), `FavoriteControllerIntegrationTest` (2), `FoodCultureControllerIntegrationTest` (2), `FrontendWorkflowIntegrationTest` (2), `HealthControllerIntegrationTest` (3), `ReviewAndBookingAvailabilityIntegrationTest` (3), `TourPackageControllerIntegrationTest` (4), `VisitorProfileControllerIntegrationTest` (3), `ApiResponseTest` (3), `GlobalExceptionHandlerTest` (3), `JwtSecurityIntegrationTest` (2), `JwtTokenProviderTest` (2), `UserAccountServiceIntegrationTest` (1).

### 8.4 Detailed Test-Case Matrix

All cases below reflect **verified automated test assertions** executed in `./mvnw.cmd test` on December 21, 2026:

| Test ID | Feature | Test Scenario | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Layered Architecture (`ArchitectureDependencyTest`) | Verify `domain`, `service`, `repository`, `controller`, and `security` have no forbidden cross-layer/framework imports. | All 5 boundary checks pass with zero violations. | 5/5 assertions passed (`0.424s`). | **Pass** |
| **TC-02** | Database Seed & Flyway (`TourismCatalogSeedIntegrationTest`) | Boot repository context with Flyway `V1`–`V11` and count seeded destinations & distinct regions. | 53 destinations across 14 distinct regions; `lalibela-rock-hewn-churches` present. | 53 destinations and 14 regions verified (`0.420s`). | **Pass** |
| **TC-03** | Visitor Registration & Privilege Escalation (`AuthControllerIntegrationTest`) | `POST /api/v1/auth/register` with `"role": "ADMIN"` and duplicate email resubmit. | First call returns `201`, forces `VISITOR`, hides `passwordHash`; duplicate returns `409 CONFLICT`. | Returned `201` with `VISITOR` and `409 CONFLICT` on duplicate. | **Pass** |
| **TC-04** | Login & Account Status Enumeration Guard (`AuthControllerIntegrationTest`) | Login with valid credentials, wrong password, unknown email, and deactivated account. | Active returns `200` + Bearer JWT; wrong password (even on disabled user) returns `401`; valid creds on disabled returns `403`. | All 5 login assertions matched expected codes. | **Pass** |
| **TC-05** | Refresh Token Rotation & Logout (`AuthControllerIntegrationTest`) | Verify SHA-256 storage, refresh rotation invalidating previous token, logout revocation, and expired token rejection. | Old rotated token and logged-out token both return `401 UNAUTHORIZED`. | Rotation and revocation verified (`5/5` class tests passed). | **Pass** |
| **TC-06** | JWT Filter & RBAC (`JwtSecurityIntegrationTest`, `AuthControllerIntegrationTest`) | Access `/api/v1/auth/me` unauthenticated/with JWT; access `/api/v1/admin/**` as `VISITOR` vs. `ADMIN`; use JWT of deactivated user. | Unauthenticated/tampered/expired/deactivated JWT returns `401`; `VISITOR` on admin route returns `403`; `ADMIN` passes filter. | All JWT & RBAC assertions passed. | **Pass** |
| **TC-07** | Password Change & Token Invalidation (`ReviewAndBookingAvailabilityIntegrationTest`) | Change password via `POST /api/v1/auth/change-password`, then attempt login with old and new passwords. | Old password returns `401`; new password returns `200`. | Verified (`3/3` class tests passed). | **Pass** |
| **TC-08** | Public Destinations, Events, Tours, Pricing (`Destination*`, `Event*`, `TourPackage*`) | Filter, sort, resolve by UUID/slug, reject invalid sort fields/page sizes, calculate `USD`/`ETB` estimates. | Valid queries return `200` `PagedResponse`; invalid params return `400 VALIDATION_ERROR`. | 17/17 tests across these 3 suites passed. | **Pass** |
| **TC-09** | End-to-End Planner, Bookings & Admin (`FrontendWorkflowIntegrationTest`) | Register -> login -> profile -> toggle favorites -> trip create/add/remove/delete -> tour (`97,000 ETB`) & hotel (`42,000 ETB`) bookings -> cancel -> admin overview (`53` destinations) & user deactivation. | Complete workflow succeeds end-to-end with accurate `BigDecimal` totals and admin KPI counts. | 2/2 E2E workflow tests passed (`1.021s`). | **Pass** |
| **TC-10** | Hotel Room Overbooking Guard (`ReviewAndBookingAvailabilityIntegrationTest`) | Book 3 overlapping stays for Lalibela Deluxe View Room (`availableCount = 3`), then submit 4th overlapping booking and a non-overlapping booking. | 1st–3rd succeed (`201`); 4th overlapping returns `409 CONFLICT`; adjacent check-in (`2027-06-04`) succeeds (`201`). | Overlap conflict and adjacent availability verified. | **Pass** |
| **TC-11** | Reviews & Admin Moderation (`ReviewAndBookingAvailabilityIntegrationTest`) | Submit review (`201`), submit duplicate (`409`), verify public avg `5.0`/`count=1`, admin hide (`published=false`), verify public `count=0`, delete. | Duplicate blocked (`409`); public listing reflects moderation state immediately. | Verified (`3/3` tests passed). | **Pass** |
| **TC-12** | Guzo AI Travel Guide (`FrontendWorkflowIntegrationTest`) | `POST /api/v1/travel-guide/ask` without `GEMINI_API_KEY` and with conversation history. | Returns `200 OK` with grounded fallback answer (`fallbackUsed: true`, `model: gemini-flash-latest`). | Verified (`200 OK` with fallback payload). | **Pass** |
| **TC-13** | Admin Image Upload (`AdminUploadIntegrationTest`) | Upload valid/invalid image files to `POST /api/v1/admin/uploads/images`. | Valid image stored and URL returned; invalid files rejected. | 1/1 test passed (`2.900s`). | **Pass** |
| **TC-14** | Manual Postman / Live MySQL E2E Verification | Execute API collection against live MySQL (`dev` profile) and deployed URL. | All endpoints succeed against live MySQL schema. | `[TO BE VERIFIED: Attach Postman results]` | **Pending Evidence** |

### 8.5 Frontend Lint & Build Verification (CI Interface Check)

Because `.github/workflows/ci-cd.yml` runs both backend and frontend CI checks before auto-deploying `main`, the frontend CI commands were also executed locally on December 21, 2026:
- `cd frontend; npm run lint` (`oxlint`): **0 errors**, 18 warnings across 54 files (`247ms`).
- `cd frontend; npm run build` (`vite build`): **`vite v8.4.4` succeeded in 2.16s**, bundling 2,290 modules into `dist/`.

### 8.6 Identified Bugs, Corrections, and Remaining Testing Needs

#### Bugs Identified and Fixed During Development (Verified in Git History & Project Records)
1. **Flyway Test Context Failure:** Early integration tests failed with `Table "USERS" not found` because `application-test.yml` initially had `flyway.enabled: false`; fixed by enabling Flyway (`flyway.enabled: true`) alongside `ddl-auto: validate` so every test run validates all SQL migrations.
2. **CI Runner Maven Wrapper Permission:** `backend/mvnw` initially lacked Linux execute permissions (`100644`), causing `ubuntu-latest` CI runs to fail; fixed via `git update-index --chmod=+x` and explicit `chmod +x mvnw` in `.github/workflows/ci-cd.yml`.
3. **Gemini API Hang & Model Resilience (`5f261b4`):** Added explicit HTTP connect/read timeouts (`6s`/`15s`) and automatic fallback to `gemini-flash-lite-latest` in `GeminiTravelGuideClient` so external AI latency cannot block backend request threads.
4. **Account Enumeration Prevention (`AuthControllerIntegrationTest`):** Ensured login checks password validity prior to checking `AccountStatus.DEACTIVATED`, returning `401` on bad credentials regardless of account status.
5. **Hotel Double-Booking Prevention:** Added `countOverlappingActiveRoomBookings` in `BookingService` / `JpaBookingRepository` to guard room `availableCount` across intersecting check-in/check-out ranges.

#### Remaining Testing Needs
- Execute live **MySQL 8+** smoke tests (since automated CI tests run against H2 `MODE=MySQL` rather than a live MySQL container).
- Capture **Postman** manual test execution screenshots/reports for external submission evidence.

### 8.7 Testing Evidence Placeholders

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-8-1-maven-tests.png`]**
*Caption: Figure 8.1. Successful execution of all 86 backend unit, architecture, repository, and integration tests (`./mvnw.cmd test`).*
- **Where to capture:** PowerShell / Terminal in `backend/` -> run `.\mvnw.cmd test` -> screenshot the final Reactor Summary (`BUILD SUCCESS`, module test counts `11`, `1`, `6`, `68`).

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-8-2-postman-tests.png`]**
*Caption: Figure 8.2. Postman API testing results verifying authentication, catalog, bookings, and RBAC error handling.*
- **Where to capture:** Postman -> run requests against `http://localhost:8080` (or deployed Render URL) for `/api/v1/health`, `/api/v1/auth/login`, `/api/v1/destinations`, `/api/v1/bookings/tours`, and `/api/v1/admin/overview` -> capture the status code (`200`/`201`/`403`) and JSON response body (or Collection Runner summary).

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-8-3-frontend-lint-build.png`]**
*Caption: Figure 8.3. Frontend `oxlint` and `vite build` verification matching `frontend-ci`.*
- **Where to capture:** Terminal in `frontend/` -> run `npm run lint` and `npm run build` -> screenshot `0 errors` and `dist/` bundle output.

---

## Chapter 9: DevOps and CI/CD

### 9.1 CI/CD Concepts Applied and Pipeline Flow

EthioTour implements **Continuous Integration (CI)** and **Continuous Deployment (CD)** using **GitHub Actions** (`.github/workflows/ci-cd.yml`):
- **Automated Gatekeeping on PRs and Pushes:** Every push or pull request targeting `main` or `develop` triggers automated compilation, unit/integration/architecture tests, linting, and production packaging.
- **Artifact Retention:** Backend Surefire XML test reports and frontend `dist/` bundles are uploaded as workflow artifacts for post-run inspection.
- **Secret Protection:** Production deployment webhook URLs are isolated inside **GitHub Repository Secrets** (`RENDER_DEPLOY_HOOK_URL`, `VERCEL_DEPLOY_HOOK_URL`), never hardcoded in source control.
- **Protected Auto-Deploy:** The `deploy` job runs **only** when both `backend-ci` and `frontend-ci` succeed on a `push` event to `main`.

```mermaid
flowchart LR
    TRIGGER["Trigger: Push or PR\n(main / develop)"] --> BCI["Job 1: backend-ci\nJava 21 + ./mvnw -B test\n+ ./mvnw -B package -DskipTests"]
    TRIGGER --> FCI["Job 2: frontend-ci\nNode 20 + npm ci\n+ oxlint + vite build"]
    BCI --> ART1["Upload Artifact:\nbackend-test-reports"]
    FCI --> ART2["Upload Artifact:\nfrontend-dist"]
    BCI --> GATE{"Push to main\n& both jobs pass?"}
    FCI --> GATE
    GATE -->|"Yes"| DEP["Job 3: deploy\nPOST RENDER_DEPLOY_HOOK_URL\nPOST VERCEL_DEPLOY_HOOK_URL"]
    GATE -->|"PR or develop"| STOP["Stop after CI verification"]
```

*Caption: Figure 9.1 — GitHub Actions CI/CD workflow execution graph defined in `.github/workflows/ci-cd.yml`.*

### 9.2 GitHub Actions Workflow Configuration

The actual workflow file at `.github/workflows/ci-cd.yml` defines three coordinated jobs:

```yaml
name: EthioTour CI/CD Pipeline

on:
  push:
    branches: [main, develop]
  pull_request:
    branches: [main, develop]

jobs:
  backend-ci:
    name: Backend Test & Build (Java 21)
    runs-on: ubuntu-latest
    defaults:
      run:
        working-directory: backend
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: "21"
          cache: maven
          cache-dependency-path: backend/pom.xml
      - run: chmod +x mvnw
      - run: ./mvnw -B test
      - run: ./mvnw -B package -DskipTests
      - if: always()
        uses: actions/upload-artifact@v4
        with:
          name: backend-test-reports
          path: backend/**/target/surefire-reports/*.xml
          if-no-files-found: ignore

  frontend-ci:
    name: Frontend Lint, Test & Build (Node 20)
    runs-on: ubuntu-latest
    defaults:
      run:
        working-directory: frontend
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-node@v4
        with:
          node-version: "20"
          cache: npm
          cache-dependency-path: frontend/package-lock.json
      - run: npm ci
      - run: npm run lint
      - run: npm test --if-present
      - run: npm run build
      - uses: actions/upload-artifact@v4
        with:
          name: frontend-dist
          path: frontend/dist

  deploy:
    name: Auto-Deploy Production (main only)
    needs: [backend-ci, frontend-ci]
    if: github.ref == 'refs/heads/main' && github.event_name == 'push'
    runs-on: ubuntu-latest
    steps:
      - name: Trigger backend deployment (Render)
        env:
          RENDER_DEPLOY_HOOK_URL: ${{ secrets.RENDER_DEPLOY_HOOK_URL }}
        run: |
          if [ -z "$RENDER_DEPLOY_HOOK_URL" ]; then
            echo "::notice::RENDER_DEPLOY_HOOK_URL secret is not configured yet; skipping backend deploy trigger."
            exit 0
          fi
          curl -fsSL -X POST "$RENDER_DEPLOY_HOOK_URL"
          echo "Backend deploy hook triggered successfully."
      - name: Trigger frontend deployment (Vercel / Netlify)
        env:
          FRONTEND_DEPLOY_HOOK_URL: ${{ secrets.VERCEL_DEPLOY_HOOK_URL }}
        run: |
          if [ -z "$FRONTEND_DEPLOY_HOOK_URL" ]; then
            echo "::notice::VERCEL_DEPLOY_HOOK_URL secret is not configured yet; skipping frontend deploy trigger."
            exit 0
          fi
          curl -fsSL -X POST "$FRONTEND_DEPLOY_HOOK_URL"
          echo "Frontend deploy hook triggered successfully."
```

### 9.3 Pipeline Jobs, Triggers, and Verification Steps

| Job | Runner | Triggers | Steps Performed | Output Artifacts |
| :--- | :--- | :--- | :--- | :--- |
| **`backend-ci`** | `ubuntu-latest` | `push` / `pull_request` on `main`, `develop` | JDK 21 Temurin setup with Maven cache, `chmod +x mvnw`, `./mvnw -B test` (all 86 tests), `./mvnw -B package -DskipTests` (executable JAR build). | `backend-test-reports` (`surefire-reports/*.xml`) |
| **`frontend-ci`** | `ubuntu-latest` | `push` / `pull_request` on `main`, `develop` | Node 20 setup with npm cache, `npm ci`, `oxlint`, `npm test --if-present`, `vite build`. | `frontend-dist` (`frontend/dist`) |
| **`deploy`** | `ubuntu-latest` | `push` on `main` after `backend-ci` + `frontend-ci` pass | Sends `POST` requests via `curl -fsSL` to Render backend deploy hook and Vercel/Netlify frontend deploy hook when secrets are set. | Deployment trigger logs |

### 9.4 Environment Variables and GitHub Secrets (Step-by-Step Setup)

To enable automated deployment from GitHub Actions without exposing sensitive credentials in `.github/workflows/ci-cd.yml`:

1. Open your GitHub repository -> **Settings** -> **Secrets and variables** -> **Actions** -> **New repository secret**.
2. Add the two CI deployment hook secrets:
   - `RENDER_DEPLOY_HOOK_URL`: Copy the **Deploy Hook** URL from your Render Web Service **Settings** tab.
   - `VERCEL_DEPLOY_HOOK_URL`: Copy the **Deploy Hook** URL from your Vercel (or Netlify) project **Settings -> Git -> Deploy Hooks** tab.
3. Add application runtime secrets inside your **Render Environment** panel (never in Git or GitHub Actions YAML):
   - `SPRING_PROFILES_ACTIVE=prod`
   - `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
   - `JWT_SECRET` (cryptographically random `>= 32`-byte string)
   - `CORS_ALLOWED_ORIGINS` (production frontend URL, e.g., `https://ethiotour.vercel.app`)
   - `GEMINI_API_KEY` (optional)

### 9.5 Failure Detection, Troubleshooting, and Current CI/CD Gaps

#### How to Identify and Fix Test or Deployment Failures
1. **Locate the Failing Step:** Open **GitHub -> Actions -> failing workflow run** and click the red job (`backend-ci`, `frontend-ci`, or `deploy`).
2. **Maven Test / Flyway Migration Failure (`backend-ci`):** Expand `Run unit, integration, and architecture tests` or download the `backend-test-reports` artifact. Common causes include SQL incompatible with H2 `MODE=MySQL`, duplicate Flyway version numbers (`V<n>`), or an `ArchitectureDependencyTest` import violation. Fix locally, verify `./mvnw.cmd test` passes, and push a new commit.
3. **Compilation / Wrapper Permission Failure:** Verify Java 21 compatibility and confirm `chmod +x mvnw` succeeds.
4. **Deployment Hook Failure (`deploy`):** `curl -fsSL` exits non-zero on HTTP 4xx/5xx responses; verify the Render/Vercel webhook URL in GitHub Secrets is valid and active, then re-run failed jobs in Actions.

#### Honest Assessment of Current CI/CD Gaps
- **Live Deploy Hooks Conditional:** In `.github/workflows/ci-cd.yml`, if `RENDER_DEPLOY_HOOK_URL` or `VERCEL_DEPLOY_HOOK_URL` is unset, the workflow emits a `::notice::` and exits `0` without actually deploying. Live secret configuration and successful deployment execution must be verified on GitHub Actions.
- **No Static Code-Quality Plugin in Backend CI:** While `frontend-ci` runs `oxlint`, `backend-ci` relies on compiler warnings and `ArchitectureDependencyTest`; dedicated backend static-analysis/coverage plugins (Checkstyle, SpotBugs, JaCoCo) are not yet configured in `backend/pom.xml`.
- **In-Memory Test DB in CI:** `backend-ci` tests against H2 (`MODE=MySQL`) rather than spinning up a MySQL service container.

### 9.6 CI/CD Evidence Placeholders

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-9-2-actions-success.png`]**
*Caption: Figure 9.2. Successful GitHub Actions CI/CD execution on `main` (`backend-ci`, `frontend-ci`, `deploy`).*
- **Where to capture:** `https://github.com/Mikiyas97/EthioTour/actions` -> open the latest green run of `EthioTour CI/CD Pipeline` -> capture the summary graph showing all jobs green and uploaded artifacts (`backend-test-reports`, `frontend-dist`).

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-9-3-actions-failure-fix.png`]**
*Caption: Figure 9.3. CI/CD failure detection and resolution evidence in GitHub Actions.*
- **Where to capture:** GitHub Actions -> open any failed run (showing the exact error log) or a PR check that caught an error before the subsequent green fix run.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-9-4-github-secrets.png`]**
*Caption: Figure 9.4. Configured GitHub Actions Secrets (`RENDER_DEPLOY_HOOK_URL`, `VERCEL_DEPLOY_HOOK_URL`).*
- **Where to capture:** GitHub `Settings -> Secrets and variables -> Actions` -> capture only the secret **names** and update timestamps (secret values are automatically hidden by GitHub).

---

## Chapter 10: Hosting and Deployment

### 10.1 Deployment Architecture Overview

Based on `.github/workflows/ci-cd.yml`, EthioTour is architected for split cloud hosting:
- **Backend API Hosting:** **Render** (Java 21 Spring Boot executable JAR built via `./mvnw -B package -DskipTests`, triggered via `RENDER_DEPLOY_HOOK_URL`).
- **Database Hosting:** Managed **MySQL** database instance (`[TO BE VERIFIED: Provider, e.g., Aiven / Railway / PlanetScale / Render MySQL]`) connected via `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.
- **Frontend Hosting:** **Vercel** or **Netlify** (static bundle built from `frontend/dist` and pointed at the deployed backend via `VITE_API_BASE_URL`, triggered via `VERCEL_DEPLOY_HOOK_URL`).

```mermaid
flowchart LR
    DEV["Developer Push to main"] --> GHA["GitHub Actions\n(backend-ci + frontend-ci)"]
    GHA -->|"POST RENDER_DEPLOY_HOOK_URL"| RENDER["Render Backend\n(Spring Boot :8080 / HTTPS)"]
    GHA -->|"POST VERCEL_DEPLOY_HOOK_URL"| VERCEL["Vercel / Netlify\n(React SPA)"]
    RENDER -->|"JDBC + Flyway V1-V11"| MYSQL[("Managed MySQL DB")]
    RENDER -->|"HTTPS REST"| GEMINI["Google Gemini API"]
    VERCEL -->|"HTTPS /api/v1/**\n(CORS_ALLOWED_ORIGINS)"| RENDER
```

*Caption: Figure 10.1 — EthioTour target production deployment architecture.*

### 10.2 Backend Production Configuration (`application-prod.yml`)

When `SPRING_PROFILES_ACTIVE=prod` is active:
- `spring.jpa.show-sql: false` (prevents SQL query logging overhead and payload leakage).
- `spring.jpa.hibernate.ddl-auto: validate` (enforces Flyway schema integrity).
- `springdoc.api-docs.enabled` and `springdoc.swagger-ui.enabled` default to `false` unless `SWAGGER_ENABLED=true`.
- `logging.level.com.ethiotour.backend: INFO`.
- `JwtTokenProvider` refuses startup if `JWT_SECRET` is blank or shorter than 32 bytes.

### 10.3 Production Database and Storage Considerations

1. **Flyway Auto-Migration:** With `FLYWAY_ENABLED=true`, deploying the Spring Boot JAR automatically runs `V1`–`V11` against the production MySQL database, creating all 19 tables and seeding catalog/demo data. *(In production, default demo passwords in `V8` should be rotated or removed if non-demo public access is intended.)*
2. **Ephemeral Filesystem Warning:** Render's standard container disk is ephemeral across redeploys unless a Render Persistent Disk is mounted at `APP_STORAGE_UPLOAD_DIR` (`StorageProperties.uploadDir`). Seeded images in `backend/uploads/images` are bundled in the repo, whereas newly uploaded admin images require persistent storage.

### 10.4 Step-by-Step Deployment Guide, Public URLs & Group Demo Script

#### Step-by-Step Production Deployment Workflow
1. **Provision Managed MySQL Database:** Create a free/starter MySQL database (e.g., Aiven, Railway, or Clever Cloud) and copy its JDBC URL, username, and password.
2. **Deploy Backend on Render:**
   - Create a Render **Web Service** connected to `Mikiyas97/EthioTour` with Root Directory `backend`.
   - Build command: `./mvnw -B package -DskipTests`
   - Start command: `java -jar controller/target/controller-0.0.1-SNAPSHOT.jar`
   - Set environment variables: `SPRING_PROFILES_ACTIVE=prod`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET` (32+ chars), `FLYWAY_ENABLED=true`, `CORS_ALLOWED_ORIGINS` (your Vercel/Netlify URL), and optional `GEMINI_API_KEY`.
   - Copy Render's **Deploy Hook** URL into GitHub Secret `RENDER_DEPLOY_HOOK_URL`.
3. **Deploy Frontend on Vercel / Netlify:**
   - Connect `Mikiyas97/EthioTour` with Root Directory `frontend`, build command `npm run build`, output directory `dist`, and environment variable `VITE_API_BASE_URL=<your-render-backend-url>`.
   - Copy the Vercel/Netlify Deploy Hook URL into GitHub Secret `VERCEL_DEPLOY_HOOK_URL`.
4. **Verify Production Endpoints:**

| Component | Expected Public URL | Verification Status |
| :--- | :--- | :--- |
| **Backend Health Endpoint** | `[TO BE VERIFIED: https://<render-service>.onrender.com/api/v1/health]` | `[TO BE VERIFIED]` |
| **Backend Catalog Endpoint** | `[TO BE VERIFIED: https://<render-service>.onrender.com/api/v1/destinations]` | `[TO BE VERIFIED]` |
| **Frontend Public URL** | `[TO BE VERIFIED: https://<app>.vercel.app]` | `[TO BE VERIFIED]` |

**Production Verification Steps (execute after deployment):**
1. Call `GET <backend-url>/api/v1/health` and confirm HTTP `200` with `database.status = "UP"`.
2. Call `GET <backend-url>/api/v1/destinations` and confirm seeded destinations return from production MySQL.
3. Verify `CORS_ALLOWED_ORIGINS` matches the live Vercel/Netlify origin by performing login and booking flows from the deployed frontend.
4. Verify unauthorized `GET <backend-url>/api/v1/admin/overview` returns `401 UNAUTHORIZED`.

#### 5-Minute Live Group Demonstration Checklist (Course Rubric Section 8)
During the oral presentation, each member should demonstrate their area using live tools:
1. **Jira Board (1 min):** Show `ETD` board, Epics, individual assignees, and completed tasks.
2. **GitHub Collaboration (1 min):** Show branches (`main`, `develop`, `feature/ETD-*`), commits, closed PRs (`#5`, `#6`), and `Insights -> Contributors`.
3. **Testing & CI/CD (1.5 min):** Show `./mvnw.cmd test` (`86/86` passing), Postman/Swagger call, and `.github/workflows/ci-cd.yml` green run on GitHub Actions.
4. **Live Deployed App (1.5 min):** Open the public URL, verify `/api/v1/health`, browse destinations, sign in as demo traveler/admin, and explain each member's implemented contribution.

### 10.5 Deployment Evidence Placeholders

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-10-2-render-backend.png`]**
*Caption: Figure 10.2. Production backend service deployed on Render (`Live` status).*
- **Where to capture:** Render Dashboard -> EthioTour backend service -> `Events`/`Logs` showing successful Spring Boot + Flyway startup and `Live` badge.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-10-3-live-api-health.png`]**
*Caption: Figure 10.3. Verification of live production `/api/v1/health` and `/api/v1/destinations` responses.*
- **Where to capture:** Browser or Postman hitting `<render-url>/api/v1/health` -> URL bar and JSON `200 OK` response clearly visible.

**[SCREENSHOT REQUIRED — DROP IMAGE HERE: `docs/screenshots/fig-10-4-live-frontend.png`]**
*Caption: Figure 10.4. Public EthioTour frontend connected to the live production backend.*
- **Where to capture:** Public Vercel/Netlify URL in browser -> show loaded destinations/booking/login working with the URL bar visible.

---

## Chapter 11: Results and Discussion

### 11.1 Project Achievements and Implemented Scope

1. **Clean 4-Module Spring Boot 4.2.0 Backend:** Enforced strict architectural separation across `domain`, `service`, `repository`, and `controller` modules, verified automatically by `ArchitectureDependencyTest`.
2. **Comprehensive Relational Schema & Dataset:** Delivered 11 Flyway migrations managing 19 MySQL tables and seeding 53 destinations, 14 destination regions, 11 curated region profiles, 6 experiences, 4 tour packages, 4 events, 4 food & culture items, 96 accommodations, 190 rooms, and 4 travel guide sections.
3. **Production-Grade Security & Business Rules:** Implemented BCrypt hashing, startup-enforced `>= 32`-byte JWT signing, SHA-256 refresh-token rotation, active-account filter checks, RBAC (`VISITOR`/`ADMIN`), deterministic `BigDecimal` pricing, room-overlap concurrency guards, one-review-per-item enforcement, and magic-byte upload validation.
4. **High Automated Test Verification:** Achieved **86/86 passing backend tests** across 30 test suites and verified zero-error frontend lint/build checks.

### 11.2 Addressing the Original Problem

EthioTour directly resolves the fragmentation of Ethiopian tourism information by unifying structured heritage, pricing, local time (`LT`/`LC`), and nearby stay data behind a single documented REST API. Travelers can discover destinations, query the Gemini-powered Guzo assistant, bookmark favorites, plan multi-day trips, and submit simulated bookings without room overbooking, while administrators govern catalog visibility, bookings, reviews, and user accounts from protected endpoints.

### 11.3 Technical Challenges and Implemented Solutions

| Challenge Encountered | Engineering Solution Implemented |
| :--- | :--- |
| **Database Engine Migration (PostgreSQL to MySQL)** | Refactored SQL migrations, `application.yml` (`com.mysql.cj.jdbc.Driver`, `preferred_uuid_jdbc_type: CHAR`), `repository/pom.xml` (`flyway-mysql`, `mysql-connector-j`), and `application-test.yml` (`H2 MODE=MySQL`) in commit `b9aa397` so all 11 migrations run identically in local MySQL and H2 tests. |
| **Preventing Cross-Layer Coupling** | Split the backend into 4 Maven modules with repository port interfaces inside `service` and enforced import rules in `ArchitectureDependencyTest`. |
| **Hotel Double-Booking Across Overlapping Dates** | Implemented `countOverlappingActiveRoomBookings` in `JpaBookingRepository` and checked `overlapping >= availableCount` inside `BookingService.createHotelBooking`. |
| **External AI Latency & Missing API Keys** | Added explicit `6s` connect / `15s` read timeouts, fallback model switching (`gemini-flash-lite-latest`), and deterministic offline fallback replies in `GeminiTravelGuideClient`. |
| **Deactivated Users Holding Unexpired JWTs** | Configured `JwtAuthenticationFilter` to load user status via `CustomUserDetailsService.loadUserById` per request and combined account deactivation with `refreshTokenService.revokeAllForUser`. |

### 11.4 Teamwork Challenges and Lessons Learned

- **Synchronizing Distributed Branches & Schemas:** Coordinating migrations across three developers required strict Flyway monotonic versioning rules (`CONTRIBUTING.md`) and pull request checklists (`.github/pull_request_template.md`) to prevent `V<n>` collisions.
- **Documentation Drift Across Rapid Iterations:** Some early documentation (`backend/README.md`, `CONTRIBUTING.md`) and Jira ticket descriptions (`ETD-3`, `ETD-48`–`50`, `ETD-57`–`60`) lagged behind architectural refactors (PostgreSQL -> MySQL, unified `trips` schema, boolean review `published` flag). Regular alignment between code, Jira, and docs was a key engineering takeaway.

### 11.5 Current Limitations

1. **No Real Payment Processing:** Bookings are simulated for academic demonstration.
2. **Ephemeral Local Image Uploads:** `AdminUploadController` writes to local disk (`backend/uploads/images`), risking uploaded asset loss on stateless cloud containers without persistent storage or S3/Cloudinary.
3. **No Background Token Cleanup Job:** Expired/revoked `refresh_tokens` rows remain in MySQL until purged manually (no `@Scheduled` cleanup task yet).
4. **Incomplete Live Deployment & Jira Board Sync Evidence:** Deployment hooks exist in `.github/workflows/ci-cd.yml`, and the team reports all tasks completed, but live Render/Vercel URLs, live GitHub Actions execution screenshots, and synchronized Jira board screenshots still need to be attached.

---

## Chapter 12: Conclusion and Future Work

### 12.1 Overall Conclusion

The **EthioTour** project successfully demonstrates how modern software engineering principles and tools—layered multi-module architecture, Flyway schema migrations, stateless JWT security, automated unit/integration testing, Agile tracking in Jira, Git branching/PR reviews, and GitHub Actions CI/CD—combine to build a reliable tourism backend platform. All **86 automated backend tests** pass cleanly without skipped assertions, providing high confidence in core authentication, catalog, planning, booking, review, and administrative workflows.

### 12.2 Software Engineering Practices Applied

- **Modular Clean Architecture:** 4-module Maven separation (`domain`, `service`, `repository`, `controller`) guarded by `ArchitectureDependencyTest`.
- **Database Version Control:** Repeatable Flyway migrations (`V1`–`V11`) with Hibernate `validate` mode.
- **Agile & Version Control Discipline:** 79 Jira `ETD` work items mapped to feature branches, conventional commits, PR templates, and peer merges.
- **Automated Quality & Delivery:** Multi-layer automated testing (`JUnit 5`, `MockMvc`, `H2`) integrated into `.github/workflows/ci-cd.yml`.

### 12.3 Potential Improvements and Future Features

1. **Cloud Object Storage for Media:** Replace local filesystem uploads in `AdminUploadController` with AWS S3, Cloudflare R2, or Cloudinary for durable production asset hosting.
2. **Payment Gateway & Email Notifications:** Integrate Chapa / Telebirr / Stripe sandboxes and SMTP booking confirmation emails.
3. **CI/CD Quality Gates & Testcontainers:** Add JaCoCo coverage thresholds, Checkstyle/SpotBugs, and a Dockerized MySQL service container in `.github/workflows/ci-cd.yml`.
4. **Scheduled Refresh Token Pruning:** Add a scheduled Spring task to purge expired `refresh_tokens` rows periodically.
5. **Cleanup of Legacy PostgreSQL References:** Update remaining "PostgreSQL" strings in `HealthController.java`, `backend/README.md`, and `CONTRIBUTING.md` to match the active MySQL configuration.

---

## References

1. **Java 21 Documentation (Oracle):** https://docs.oracle.com/en/java/javase/21/
2. **Spring Boot Reference Documentation (4.x):** https://docs.spring.io/spring-boot/index.html
3. **Spring Security Reference Documentation:** https://docs.spring.io/spring-security/reference/index.html
4. **Spring Data JPA Reference Documentation:** https://docs.spring.io/spring-data/jpa/reference/
5. **Flyway Database Migrations Documentation:** https://documentation.red-gate.com/fd
6. **MySQL 8.0 Reference Manual:** https://dev.mysql.com/doc/refman/8.0/en/
7. **JJWT (Java JWT) Library Repository:** https://github.com/jwtk/jjwt
8. **Springdoc OpenAPI / Swagger Documentation:** https://springdoc.org/
9. **Google Gemini API Documentation:** https://ai.google.dev/gemini-api/docs
10. **JUnit 5 User Guide:** https://junit.org/junit5/docs/current/user-guide/
11. **GitHub Actions Documentation:** https://docs.github.com/en/actions
12. **Render Web Services & Deploy Hooks Documentation:** https://render.com/docs/deploy-hooks
13. **Vercel Documentation (Frontend Hosting):** https://vercel.com/docs
14. **React Documentation (Client Interface):** https://react.dev/

---

## Appendices

### Appendix A: Jira Project Evidence (`ETD`)
- `[INSERT FIGURE 5.1: Jira Board Screenshot]`
- `[INSERT FIGURE 5.2: Jira Epics & Backlog Screenshot]`
- `[INSERT FIGURE 5.3: Jira Individual Task Assignments Screenshot]`

### Appendix B: Git and GitHub Evidence
- `[INSERT FIGURE 6.1: GitHub Repository Main View Screenshot]`
- `[INSERT FIGURE 6.2: GitHub Branches Screenshot]`
- `[INSERT FIGURE 6.3: GitHub Commit History Screenshot]`
- `[INSERT FIGURE 6.4: GitHub Pull Requests & Code Review Screenshot]`
- `[INSERT FIGURE 6.5: GitHub Contributors Graph Screenshot]`

### Appendix C: Backend Implementation & API Evidence
- `[INSERT FIGURE 7.1: Swagger UI (/swagger-ui.html) Screenshot]`
- `[INSERT FIGURE 7.2: Postman Authenticated Request/Response Screenshot]`

### Appendix D: Software Testing Evidence
- `[INSERT FIGURE 8.1: Maven ./mvnw.cmd test Terminal Output (86/86 Passed)]`
- `[INSERT FIGURE 8.2: Postman Collection / Manual API Test Results]`
- `[INSERT FIGURE 8.3: Frontend oxlint & vite build Terminal Output]`

### Appendix E: DevOps & GitHub Actions CI/CD Evidence
- `[INSERT FIGURE 9.2: GitHub Actions Successful CI/CD Pipeline Run]`
- `[INSERT FIGURE 9.3: GitHub Actions Failure & Fix Evidence]`
- `[INSERT FIGURE 9.4: GitHub Repository Secrets Configuration]`

### Appendix F: Hosting & Production Deployment Evidence
- `[INSERT FIGURE 10.2: Render Backend Service Deployment Dashboard]`
- `[INSERT FIGURE 10.3: Live Public Backend /api/v1/health & /destinations Verification]`
- `[INSERT FIGURE 10.4: Live Public Frontend Connected to Production Backend]`
