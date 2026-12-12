package dev.archlab.lab003.application;

import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;
import org.springframework.stereotype.Component;

// Developer A. Fictional behaviour, not the real bKash API.
@Component("bkash")
public class BkashPaymentProvider implements PaymentProvider {

    @Override
    public PaymentResult pay(PaymentRequest request) {
        if (request.getAmount().signum() <= 0) {
            return PaymentResult.rejected("bKash: invalid amount");
        }
        return PaymentResult.accepted("bKash: payment processed");
    }
}
