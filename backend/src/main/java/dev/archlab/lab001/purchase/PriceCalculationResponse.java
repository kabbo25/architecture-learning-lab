package dev.archlab.lab001.purchase;

import java.math.BigDecimal;

public record PriceCalculationResponse(
        Long userId,
        Long courseId,
        String currency,
        BigDecimal originalPrice,
        BigDecimal discount,
        BigDecimal payableAmount
) {
}
