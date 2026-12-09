# Architecture Learning Lab

A local full-stack playground for practical debugging, architectural reasoning and interview preparation.
Each lab is a small, real application with a reproducible problem to investigate.

| Layer | Stack |
|---|---|
| Backend | Java 25 · Spring Boot 4.2 (Web MVC, Data JPA, Bean Validation) · Maven Wrapper · Liquibase (YAML) |
| Database | PostgreSQL 18 (Docker Compose) |
| Frontend | Next.js 16 (App Router) · TypeScript · pnpm · React Hook Form · TanStack Query · Tailwind CSS · shadcn/ui |
| Tests | JUnit 5 · MockMvc · Testcontainers · Playwright |

```text
architecture-learning-lab/
├── backend/                 Spring Boot app (package-by-feature: dev.archlab.lab001, ...)
├── frontend/                Next.js app (src/features/lab-001, src/app/labs/lab-001, ...)
├── docs/                    learning-progress.md, architecture-decisions.md
├── scripts/                 backend.sh, psql.sh, reset-lab.sh
├── .run/                    IntelliJ IDEA run configurations
├── docker-compose.yml       PostgreSQL
└── AGENTS.md                Rules for AI agents working in this repo
```

## Prerequisites

- Java 25 (`java -version`)
- Docker (Docker Desktop or OrbStack)
- Node.js ≥ 20.9 and pnpm 10 (`pnpm -v`)

Ports used: **3000** (frontend), **8080** (backend), **5005** (Java debugger), **5433** (PostgreSQL).

## Startup

Run each in its own terminal, from the repository root:

```bash
# 1. Database
docker compose up -d --wait

# 2. Backend  (http://localhost:8080, debugger on :5005; Liquibase migrates on startup)
./scripts/backend.sh
#    equivalent: cd backend && ./mvnw spring-boot:run

# 3. Frontend (http://localhost:3000)
cd frontend && pnpm install && pnpm dev
```

Open <http://localhost:3000> → **LAB-001 — Student Discount Bug**.

## Shutdown

```bash
# Frontend and backend: Ctrl+C in their terminals
docker compose down          # stop PostgreSQL, keep data
docker compose down -v       # stop PostgreSQL and delete all data
```

## Database access

| Setting | Value |
|---|---|
| Host / Port | `localhost` / `5433` |
| Database | `archlab` |
| User / Password | `archlab` / `archlab` |
| JDBC URL | `jdbc:postgresql://localhost:5433/archlab` |

```bash
./scripts/psql.sh                                              # interactive psql
./scripts/psql.sh -c "select * from lab001_user_profile"
./scripts/psql.sh -c "select * from lab001_course"
./scripts/psql.sh -c "select id, filename, dateexecuted from databasechangelog"   # applied Liquibase changesets
```

In IntelliJ IDEA: *Database* tool window → **+** → *Data Source* → *PostgreSQL* → use the values above.

Override the connection with `ARCHLAB_DB_URL`, `ARCHLAB_DB_USER`, `ARCHLAB_DB_PASSWORD`.

## Debugging

### Java (IntelliJ IDEA)

Open the **repository root** in IntelliJ (load the Maven project in `backend/` when prompted). Two run
configurations are shared in `.run/`:

- **Backend (BackendApplication)** — start it with the *Debug* button.
- **Attach to backend :5005** — attach to a backend started with `./scripts/backend.sh`.

Breakpoint locations for every request: `*Controller` (HTTP entry) → `*Service` (business logic) →
`*Repository` (Spring Data, inspect in the service call site or step into). LAB-001 code lives in
`backend/src/main/java/dev/archlab/lab001/`.

### Backend requests, responses and SQL

The backend console (local development settings in `backend/src/main/resources/application.yaml`) shows:

- every `/api/**` request and response with bodies (`dev.archlab.common.web` = DEBUG),
- generated SQL (`org.hibernate.SQL` = DEBUG),
- bound SQL parameter values (`org.hibernate.orm.jdbc.bind` = TRACE).

Set any of those loggers to `INFO` to silence them. You can also call the API directly:

```bash
curl -s localhost:8080/api/lab-001/users/101
curl -s -X PUT localhost:8080/api/lab-001/users/101 -H 'Content-Type: application/json' \
     -d '{"name":"Rahim","occupation":"STUDENT","studentId":"ST-101"}'
curl -s localhost:8080/api/lab-001/courses/1
curl -s -X POST localhost:8080/api/lab-001/purchases/price-calculation -H 'Content-Type: application/json' \
     -d '{"userId":101,"courseId":1}'
```

### Frontend network requests

Browser DevTools → **Network** → filter `api/lab-001`. The browser calls `localhost:3000/api/...`; Next.js
proxies those to `localhost:8080/api/...` (see `frontend/next.config.ts`). Inspect *Payload* for request
bodies and *Response* for what the backend returned. React components and form state can be inspected
with React DevTools.

## Testing

### Backend (JUnit + MockMvc + Testcontainers; Docker must be running)

```bash
cd backend
./mvnw test                                                          # all tests
./mvnw test -Dtest=StudentDiscountTests                              # one class
./mvnw test -Dtest='StudentDiscountTests#formerStudentPaysFullPrice' # one test
./mvnw -DskipTests package                                           # build the jar only
```

In IntelliJ, use the gutter ▶ icon next to any test class or method (Run or Debug).

### Frontend (Playwright; backend + database must be running)

```bash
cd frontend
pnpm test:e2e                                        # all e2e tests (starts `pnpm dev` if not running)
pnpm test:e2e -g "bug ticket"                        # tests whose title matches
pnpm test:e2e e2e/lab-001-student-discount.spec.ts   # one file
pnpm test:e2e:ui                                     # interactive UI mode
pnpm test:e2e:report                                 # open the last HTML report
pnpm lint && pnpm typecheck && pnpm build            # static checks and production build
```

The e2e tests reset Rahim to the documented initial state through the profile API before each test.

## Resetting

```bash
# Data only: drop all tables, then restart the backend so Liquibase recreates schema + seed data
./scripts/reset-lab.sh
./scripts/backend.sh

# Full reset of the database container and volume
docker compose down -v && docker compose up -d --wait   # then restart the backend

# Code: compare with / return to the original buggy baseline
git diff lab-001-baseline
git switch -c retry-lab-001 lab-001-baseline
```

## Labs

### LAB-001 — Student Discount Bug

**Business requirement.** A university course purchasing system provides a 20% discount exclusively to
students. A user profile has User ID, Name, Occupation (Student or Employee) and Student ID. The Student ID
field is displayed only when Occupation is Student. Previously entered Student ID values must remain stored
when the field becomes hidden.

**Initial data.** User 101 — Rahim — STUDENT — ST-101. Course 1 costs BDT 1,000.

**API**

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/lab-001/users/{userId}` | Fetch user profile |
| PUT | `/api/lab-001/users/{userId}` | Update user profile |
| GET | `/api/lab-001/courses/{courseId}` | Fetch course price |
| POST | `/api/lab-001/purchases/price-calculation` | Calculate purchase price |

**Bug ticket — Former students continue receiving student discounts after changing their occupation.**

1. Open Rahim's profile.
2. Verify Occupation is Student.
3. Verify Student ID is ST-101.
4. Calculate course price.
5. Verify payable amount is BDT 800.
6. Change Occupation to Employee.
7. Verify Student ID field becomes hidden.
8. Save the profile.
9. Reload the page.
10. Calculate course price again.

Expected: Discount BDT 0, payable amount BDT 1,000.
Actual: Discount BDT 200, payable amount BDT 800.

The bug-ticket tests (`StudentDiscountTests` "Bug ticket: ..." and the Playwright "bug ticket: ..." test)
fail until the bug is fixed. Track your progress in `docs/learning-progress.md`.
