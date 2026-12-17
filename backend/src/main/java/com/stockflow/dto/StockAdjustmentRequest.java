package com.stockflow.dto;

import jakarta.validation.constraints.*;

public record StockAdjustmentRequest(

    @NotNull
    @Positive
    Long productId,

    @NotNull
    @Positive
    Long locationId,

    @NotNull
    Integer quantityDelta,

    @NotBlank
    @Size(max = 200)
    String note

) {
    @AssertTrue(message = "Quantity adjustment must not be zero")
    public boolean isNonZeroDelta() {
        return quantityDelta == null || quantityDelta != 0;
    }
}