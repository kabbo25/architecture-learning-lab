package dev.archlab.lab003.domain;

import java.math.BigDecimal;

public class PaymentRequest {
    private final String orderId;
    private final BigDecimal amount;

    private PaymentRequest(String orderId, BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.orderId = orderId;
        this.amount = amount;
    }

    public static PaymentRequest create(String orderId, BigDecimal amount) {
        return new PaymentRequest(orderId, amount);
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
