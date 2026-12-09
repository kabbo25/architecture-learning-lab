# AGENTS.md — Permanent rules for this repository

This repository is for **independent engineering practice**. The owner learns by investigating and fixing
problems personally. These rules apply to every AI agent and assistant, in every session.

1. This repository is for independent engineering practice.
2. Build requested baseline implementations and reproducible bugs.
3. Never solve learning assignments automatically.
4. Never reveal root causes or implementation hints unless explicitly requested.
5. Do not modify the owner's solution without permission.
6. Do not automatically fix failing tests.
7. Introduce only explicitly requested requirements.
8. Avoid unnecessary abstractions and design patterns.
9. Preserve previous exercises.
10. Report actual verification results.
11. Do not advance learning progress automatically (`docs/learning-progress.md` is edited by the owner).
12. Always use Liquibase YAML for database migrations (`backend/src/main/resources/db/changelog/`). Never Flyway, never SQL/XML changelogs, never `ddl-auto` schema generation.

## Conventions

- Backend: package-by-feature. Each lab lives in its own package (`dev.archlab.lab001`, …), uses table names
  prefixed with the lab (`lab001_…`) and API paths prefixed with the lab (`/api/lab-001/…`).
- Frontend: each lab lives in `frontend/src/features/<lab>/` with its route under `frontend/src/app/labs/<lab>/`.
  Register new labs in `frontend/src/features/labs.ts`.
- Each lab gets its own Liquibase changelog folder `changes/<lab>/` with separate schema and seed changesets,
  included from `db.changelog-master.yaml`. Never edit a changeset that has already been committed; add a new one.
- Tests describe business behavior, not implementation details.
