package dev.archlab.lab003.domain;

import java.math.BigDecimal;

public class PaymentRequest {
    private final String orderId;
    private final BigDecimal amount;

    public PaymentRequest(String orderId, BigDecimal amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
