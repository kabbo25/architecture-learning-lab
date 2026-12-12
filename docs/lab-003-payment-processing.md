# LAB-003 — Payment Processing Framework (Software Framework Design, Lesson 02/12)

Baseline scenario as given.

## Requirement 1

Whichever payment provider is used, the payment amount must be greater than zero.
Invalid payments must not be processed even if a provider developer forgets the rule.

## Current behaviour (fictional providers, not the real APIs)

| Provider | 500 | 0 | -500 |
|---|---|---|---|
| bKash (Developer A) | Accept | Reject | Reject |
| Stripe (Developer B) | Accept | Accept | Reject |
| PayPal (Developer C) | Accept | Accept | Accept |

## Challenge

Twenty more providers will be integrated. As the framework designer, where do you put the responsibility for
amount validation, so that no developer has to implement this rule separately?

## Where things are

- Backend: `dev.archlab.lab003` — `domain/` (`PaymentRequest`, `PaymentResult`), `application/`
  (`PaymentProvider`, `PaymentProcessor`, one class per provider), `presentation/` (`PaymentController`)
- No database tables
- API: `POST /api/lab-003/payments/{bkash|stripe|paypal}` with `{"orderId":"ORDER-1","amount":500,"currency":"BDT"}`
- UI: `/labs/lab-003`
