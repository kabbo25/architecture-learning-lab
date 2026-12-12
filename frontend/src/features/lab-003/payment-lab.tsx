"use client";

import { useMutation } from "@tanstack/react-query";
import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { pay } from "./api";
import type { Currency, Provider } from "./types";

const providers: { id: Provider; name: string }[] = [
  { id: "bkash", name: "bKash" },
  { id: "stripe", name: "Stripe" },
  { id: "paypal", name: "PayPal" },
];

export function PaymentLab() {
  const [amount, setAmount] = useState("500");
  const [currency, setCurrency] = useState<Currency>("BDT");
  const payment = useMutation({
    mutationFn: (provider: Provider) => pay(provider, "ORDER-1", amount, currency),
  });

  return (
    <Card>
      <CardHeader>
        <CardTitle>Payment for ORDER-1</CardTitle>
      </CardHeader>
      <CardContent className="space-y-4">
        <div className="space-y-1">
          <Label htmlFor="amount">Amount</Label>
          <Input id="amount" type="number" value={amount} onChange={(event) => setAmount(event.target.value)} />
        </div>
        <div className="space-y-1">
          <Label htmlFor="currency">Currency</Label>
          <select
            id="currency"
            className="block h-8 rounded-lg border border-input bg-transparent px-2.5 text-sm"
            value={currency}
            onChange={(event) => setCurrency(event.target.value as Currency)}
          >
            <option value="BDT">BDT</option>
            <option value="USD">USD</option>
          </select>
        </div>
        <div className="flex gap-2">
          {providers.map((provider) => (
            <Button key={provider.id} onClick={() => payment.mutate(provider.id)} disabled={payment.isPending}>
              Pay with {provider.name}
            </Button>
          ))}
        </div>
        {payment.data && (
          <p className="text-sm" data-testid="payment-result">
            {payment.data.status} — {payment.data.message}
          </p>
        )}
        {payment.error && <p className="text-sm text-destructive">{payment.error.message}</p>}
      </CardContent>
    </Card>
  );
}
