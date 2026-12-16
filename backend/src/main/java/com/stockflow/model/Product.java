package com.stockflow.model;

import java.math.BigDecimal;

public record Product(
    Long id,
    String sku,
    String name,
    String category,
    BigDecimal price,
    int reorderLevel
) {
}