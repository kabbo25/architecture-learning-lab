package dev.archlab.lab003.presentation;

import dev.archlab.lab003.application.PaymentProcessor;
import dev.archlab.lab003.domain.Currency;
import dev.archlab.lab003.domain.PaymentRequest;
import dev.archlab.lab003.domain.PaymentResult;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/lab-003/payments")
public class PaymentController {

    private final PaymentProcessor processor;

    public PaymentController(PaymentProcessor processor) {
        this.processor = processor;
    }

    public record PaymentBody(@NotBlank String orderId, @NotNull BigDecimal amount,
                              @NotNull Currency currency) {
    }

    @PostMapping("/{provider}")
    public PaymentResult pay(@PathVariable String provider, @Valid @RequestBody PaymentBody body) {
        return processor.process(provider, PaymentRequest.create(body.orderId(), body.amount(), body.currency()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail invalidPayment(IllegalArgumentException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
    }
}
