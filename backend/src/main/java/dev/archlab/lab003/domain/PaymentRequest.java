package dev.archlab.lab003.domain;

import java.math.BigDecimal;

public class PaymentRequest {
    private final String orderId;
    private BigDecimal amount;

    public PaymentRequest(String orderId) {
        this.orderId = orderId;
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
