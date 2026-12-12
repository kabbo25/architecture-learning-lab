import type { Currency, PaymentResult, Provider } from "./types";

export async function pay(provider: Provider, orderId: string, amount: string, currency: Currency): Promise<PaymentResult> {
  const response = await fetch(`/api/lab-003/payments/${provider}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ orderId, amount, currency }),
  });
  if (!response.ok) {
    throw new Error(`Payment request failed with ${response.status}`);
  }
  return response.json() as Promise<PaymentResult>;
}
