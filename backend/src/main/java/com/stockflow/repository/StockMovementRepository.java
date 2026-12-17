package com.stockflow.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StockMovementRepository {

    private final JdbcTemplate jdbcTemplate;

    public StockMovementRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void recordAdjustment(
            Long productId,
            Long locationId,
            int quantityDelta,
            String note,
            String actor) {

        String sql = """
            INSERT INTO stock_movements (
                product_id,
                location_id,
                order_id,
                kind,
                on_hand_delta,
                reserved_delta,
                note,
                actor
            )
            VALUES (?, ?, NULL, 'ADJUSTMENT', ?, 0, ?, ?)
            """;

        jdbcTemplate.update(
                sql,
                productId,
                locationId,
                quantityDelta,
                note,
                actor
        );
    }
}