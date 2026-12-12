import type { PaymentResult, Provider } from "./types";

export async function pay(provider: Provider, orderId: string, amount: string): Promise<PaymentResult> {
  const response = await fetch(`/api/lab-003/payments/${provider}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ orderId, amount }),
  });
  if (!response.ok) {
    throw new Error(`Payment request failed with ${response.status}`);
  }
  return response.json() as Promise<PaymentResult>;
}
