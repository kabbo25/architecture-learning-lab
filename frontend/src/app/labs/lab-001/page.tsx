import Link from "next/link";
import { StudentDiscountLab } from "@/features/lab-001/student-discount-lab";

export default function Lab001Page() {
  return (
    <main className="mx-auto w-full max-w-5xl px-6 py-12">
      <Link href="/" className="text-sm text-muted-foreground hover:underline">
        ← All labs
      </Link>
      <h1 className="mt-2 text-2xl font-semibold tracking-tight">LAB-001 — Student Discount Bug</h1>
      <p className="mt-1 mb-8 text-muted-foreground">
        A 20% discount is given exclusively to students. Course price: BDT 1,000.
      </p>
      <StudentDiscountLab />
    </main>
  );
}
