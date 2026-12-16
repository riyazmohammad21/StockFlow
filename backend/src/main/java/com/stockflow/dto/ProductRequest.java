package com.stockflow.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record ProductRequest(

    @NotBlank
    @Size(max = 40)
    String sku,

    @NotBlank
    @Size(max = 120)
    String name,

    @NotBlank
    @Size(max = 60)
    String category,

    @NotNull
    @PositiveOrZero
    @Digits(integer = 10, fraction = 2)
    BigDecimal price,

    @NotNull
    @PositiveOrZero
    Integer reorderLevel

) {
}