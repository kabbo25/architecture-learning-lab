import Link from "next/link";
import { BackgroundJobsLab } from "@/features/lab-002/background-jobs-lab";

export default function Lab002Page() {
  return (
    <main className="mx-auto w-full max-w-5xl px-6 py-12">
      <Link href="/" className="text-sm text-muted-foreground hover:underline">
        ← All labs
      </Link>
      <h1 className="mt-2 text-2xl font-semibold tracking-tight">LAB-002 — Background Job Processing</h1>
      <p className="mt-1 mb-8 text-muted-foreground">
        Software Framework Design · Lesson 01. Every job must be tracked: RUNNING → work → COMPLETED.
      </p>
      <BackgroundJobsLab />
    </main>
  );
}
