package dev.archlab.lab003.application;

import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

// Shared framework: processes a payment through the chosen provider.
@Service
public class PaymentProcessor {

    private final Map<String, PaymentProvider> providers;

    public PaymentProcessor(Map<String, PaymentProvider> providers) {
        this.providers = providers;
    }

    public Optional<PaymentResult> process(String providerName, PaymentRequest request) {
        return Optional.ofNullable(providers.get(providerName))
                .map(provider -> provider.pay(request));
    }
}
