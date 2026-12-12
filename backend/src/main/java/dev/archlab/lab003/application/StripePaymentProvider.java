package dev.archlab.lab003.application;

import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;
import org.springframework.stereotype.Component;

// Developer B. Fictional behaviour, not the real Stripe API.
@Component("stripe")
public class StripePaymentProvider implements PaymentProvider {

    @Override
    public PaymentResult pay(PaymentRequest request) {
        if (request.getAmount().signum() < 0) {
            return PaymentResult.rejected("Stripe: invalid amount");
        }
        return PaymentResult.accepted("Stripe: payment processed");
    }
}
