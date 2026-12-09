# Architecture Decisions

Lightweight decision records for the lab platform itself. Lab-specific design reasoning belongs in the
owner's notes in `learning-progress.md`.

## ADR-001 — Liquibase with YAML changelogs

- **Decision:** All schema changes and seed data are Liquibase YAML changesets under
  `backend/src/main/resources/db/changelog/`. Hibernate only validates (`ddl-auto: validate`).
- **Why:** Database history is explicit, reviewable and replayable; resetting the lab is "empty the schema and
  run the migrations again".
- **Consequence:** Seed changesets use `context: dev`; the application enables the `dev` context.

## ADR-002 — Package-by-feature with isolated labs

- **Decision:** Each lab is a self-contained feature module: backend package `dev.archlab.labNNN`, tables
  prefixed `labNNN_`, API paths under `/api/lab-NNN/`, frontend code under `src/features/lab-NNN/`.
- **Why:** Labs can be added, broken and fixed independently without touching each other.
- **Consequence:** Small amounts of duplication between labs are accepted.

## ADR-003 — Plain controller → service → repository layering

- **Decision:** Each feature uses a REST controller, a service and a Spring Data repository. No extra
  abstraction layers, mappers or frameworks.
- **Why:** Beginner-friendly and gives three obvious breakpoint locations per request.

## ADR-004 — Frontend calls the backend through a Next.js rewrite

- **Decision:** The browser calls `/api/*` on the Next.js origin (`localhost:3000`); `next.config.ts`
  rewrites these to Spring Boot (`BACKEND_URL`, default `http://localhost:8080`).
- **Why:** No CORS configuration, and every backend call is visible in DevTools → Network.

## ADR-005 — Real PostgreSQL everywhere

- **Decision:** Local development uses PostgreSQL 18 from Docker Compose (host port 5433). Backend tests use
  Testcontainers with the same image and the same Liquibase changelog.
- **Why:** Behaviour in tests matches behaviour in the running app; no in-memory database differences.

## ADR-006 — Namespaced database environment variables

- **Decision:** Connection settings can be overridden with `ARCHLAB_DB_URL`, `ARCHLAB_DB_USER`,
  `ARCHLAB_DB_PASSWORD`.
- **Why:** Generic names such as `DB_PASSWORD` are commonly exported by other projects' shell setups and
  silently broke the connection during setup.
