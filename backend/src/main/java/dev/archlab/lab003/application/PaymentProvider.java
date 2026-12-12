package dev.archlab.lab003.application;

import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;

public interface PaymentProvider {
    PaymentResult pay(PaymentRequest request);
}
