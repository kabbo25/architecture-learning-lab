package dev.archlab.lab003.domain;

import java.math.BigDecimal;

public class PaymentRequest {
    private final String orderId;
    private BigDecimal amount;
    private final Currency currency;

    private PaymentRequest(String orderId, BigDecimal amount, Currency currency) {
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
    }

    public static PaymentRequest create(String orderId, BigDecimal amount, Currency currency) {
        validate(amount, currency);

        return new PaymentRequest(orderId, amount, currency);
    }

    public void changeAmount(BigDecimal newAmount) {
        validate(newAmount, this.currency);
        this.amount = newAmount;
    }

    private static void validate(BigDecimal amount, Currency currency) {
        if (amount == null || currency == null) {
            throw new IllegalArgumentException("Amount and currency are required");
        }

        BigDecimal minimum = switch (currency) {
            case BDT -> BigDecimal.TEN;
            case USD -> BigDecimal.valueOf(5);
        };
        if (amount.compareTo(minimum) < 0) {
            throw new IllegalArgumentException("Minimum amount for " + currency + " is " + minimum);
        }
    }

    public String getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }
}
