package com.stockflow.model;

public record Inventory(
        Long productId,
        String sku,
        String productName,
        Long locationId,
        String locationName,
        int onHand,
        int reserved,
        int available,
        int reorderLevel,
        boolean lowStock
) {}