# LAB-002 — Background Job Processing (Software Framework Design, Lesson 01/12)

Baseline scenario as given. Every job must: `tracker.start` → own work → `tracker.complete`.

- Backend: `dev.archlab.lab002` — `domain/` (`BackgroundJob`), `application/` (`JobTracker`, `Job`, `JobExecutor`, `EmailJob` (Developer A), `InvoiceJob` (Developer B), services), `infrastructure/` (`BackgroundJobRepository`), `presentation/` (`JobController`, `JobResponse`)
- Table: `lab002_background_job` (seed: 101 EMAIL, 102 INVOICE, both `PENDING`)
- API: `GET /api/lab-002/jobs`, `POST /api/lab-002/jobs/{jobId}/execute`
- UI: `/labs/lab-002`
