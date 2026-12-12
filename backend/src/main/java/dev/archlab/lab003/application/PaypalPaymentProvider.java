package dev.archlab.lab003.application;

import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;
import org.springframework.stereotype.Component;

// Developer C. Fictional behaviour, not the real PayPal API.
@Component("paypal")
public class PaypalPaymentProvider implements PaymentProvider {

    @Override
    public PaymentResult pay(PaymentRequest request) {
        return PaymentResult.accepted("PayPal: payment processed");
    }
}
