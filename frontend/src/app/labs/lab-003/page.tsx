import Link from "next/link";
import { PaymentLab } from "@/features/lab-003/payment-lab";

export default function Lab003Page() {
  return (
    <main className="mx-auto w-full max-w-5xl px-6 py-12">
      <Link href="/" className="text-sm text-muted-foreground hover:underline">
        ← All labs
      </Link>
      <h1 className="mt-2 text-2xl font-semibold tracking-tight">LAB-003 — Payment Processing Framework</h1>
      <p className="mt-1 mb-8 text-muted-foreground">
        Software Framework Design · Lesson 02. Every payment amount must be greater than zero, whichever provider is
        used.
      </p>
      <PaymentLab />
    </main>
  );
}
