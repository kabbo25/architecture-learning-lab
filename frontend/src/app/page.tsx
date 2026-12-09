import Link from "next/link";
import { Card, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { labs } from "@/features/labs";

export default function Dashboard() {
  return (
    <main className="mx-auto w-full max-w-3xl px-6 py-12">
      <h1 className="text-2xl font-semibold tracking-tight">Architecture Learning Lab</h1>
      <p className="mt-1 text-muted-foreground">Practical labs for debugging and architectural reasoning.</p>

      <ul className="mt-8 grid gap-4">
        {labs.map((lab) => (
          <li key={lab.id}>
            <Link href={lab.href} className="block rounded-xl transition-shadow hover:shadow-md">
              <Card>
                <CardHeader>
                  <CardTitle>
                    {lab.id} — {lab.title}
                  </CardTitle>
                  <CardDescription>{lab.summary}</CardDescription>
                </CardHeader>
              </Card>
            </Link>
          </li>
        ))}
      </ul>
    </main>
  );
}
