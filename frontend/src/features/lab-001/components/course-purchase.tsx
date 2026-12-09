"use client";

import { useMutation, useQuery } from "@tanstack/react-query";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { formatMoney, lab001Api } from "../api";
import type { PriceCalculation } from "../types";

export function CoursePurchase({
  userId,
  courseId,
  calculation,
}: {
  userId: number;
  courseId: number;
  calculation: ReturnType<typeof useCalculation>;
}) {
  const course = useQuery({ queryKey: ["lab-001", "course", courseId], queryFn: () => lab001Api.getCourse(courseId) });

  if (course.isPending) return <p className="text-muted-foreground">Loading course…</p>;
  if (course.isError) return <p className="text-destructive">Could not load course: {course.error.message}</p>;

  const result = calculation.data;

  return (
    <Card>
      <CardHeader>
        <CardTitle>Course purchase</CardTitle>
      </CardHeader>
      <CardContent className="grid gap-4">
        <p className="font-medium">{course.data.title}</p>

        <dl className="grid grid-cols-[max-content_1fr] gap-x-6 gap-y-2 text-sm">
          <dt className="text-muted-foreground">Original price</dt>
          <dd data-testid="original-price">{formatMoney(course.data.price, course.data.currency)}</dd>

          <dt className="text-muted-foreground">Applied discount</dt>
          <dd data-testid="discount">{result ? formatMoney(result.discount, result.currency) : "—"}</dd>

          <dt className="text-muted-foreground">Final payable amount</dt>
          <dd data-testid="payable-amount" className="font-semibold">
            {result ? formatMoney(result.payableAmount, result.currency) : "—"}
          </dd>
        </dl>

        <div className="flex items-center gap-3">
          <Button onClick={() => calculation.mutate({ userId, courseId })} disabled={calculation.isPending}>
            {calculation.isPending ? "Calculating…" : "Calculate price"}
          </Button>
          {calculation.isError && <span className="text-sm text-destructive">{calculation.error.message}</span>}
        </div>
      </CardContent>
    </Card>
  );
}

export function useCalculation() {
  return useMutation<PriceCalculation, Error, { userId: number; courseId: number }>({
    mutationFn: ({ userId, courseId }) => lab001Api.calculatePrice(userId, courseId),
  });
}
