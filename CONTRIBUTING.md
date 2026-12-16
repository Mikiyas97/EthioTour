# Contributing & Git Workflow

This repository uses a lightweight Scrum workflow for the EthioTour backend team.

## Branching Conventions

- `main` — Production-ready release branch. Never commit directly to `main`.
- `develop` — Integration branch for completed sprint work.
- `feature/ETD-<id>-<short-name>` — New story or task work branched from `develop` (e.g. `feature/ETD-26-jwt-auth`).
- `fix/ETD-<id>-<short-name>` — Bug fix branched from `develop` or `main` (e.g. `fix/ETD-42-profile-guard`).

## Commit Convention

Use clear, imperative commit messages referencing the Jira key when applicable:

- `feat(ETD-26): add JWT token provider and stateless filter`
- `fix(ETD-7): return structured errorCode in DomainException responses`
- `docs(ETD-12): document Git branching and Flyway rules`

## Pull Request Rules

Before merging any branch into `develop`:

1. **Tests pass**: `./mvnw.cmd test` (Windows) or `./mvnw test` (macOS/Linux) passes with zero failures.
2. **Architecture & OpenAPI**: Layer boundary tests pass and Swagger/OpenAPI annotations reflect any new or changed `/api/v1/...` endpoints.
3. **No secrets**: No `.env` files, passwords, API keys, or `JWT_SECRET` values are committed.
4. **Peer review**: At least one teammate approval is required before merging into `develop`.

## Flyway Migration Coordination

All database schema changes live in `backend/src/main/resources/db/migration/` using strictly monotonic versions:

- Naming format: `V<number>__<short_snake_case_description>.sql` (e.g. `V1__create_users_table.sql`).
- **Never edit** an already-merged migration file; create a new `V<next>__*.sql` migration instead.
- Check `develop` and open PRs before picking the next version number to avoid `V<n>` collisions across developers.
- Keep migrations compatible with PostgreSQL 15+ and H2 PostgreSQL mode (`MODE=PostgreSQL`) used by the `test` profile.
