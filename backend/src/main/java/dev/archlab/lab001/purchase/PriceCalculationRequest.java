package dev.archlab.lab001.purchase;

import jakarta.validation.constraints.NotNull;

public record PriceCalculationRequest(@NotNull Long userId, @NotNull Long courseId) {
}
