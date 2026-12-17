package com.stockflow.repository;

import com.stockflow.model.Inventory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InventoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public InventoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Inventory> findAll() {

        String sql = """
                SELECT
                    p.id AS product_id,
                    p.sku,
                    p.name AS product_name,
                    l.id AS location_id,
                    l.name AS location_name,
                    s.on_hand,
                    s.reserved,
                    (s.on_hand - s.reserved) AS available,
                    p.reorder_level,
                    (s.on_hand - s.reserved <= p.reorder_level) AS low_stock
                FROM stock s
                JOIN products p ON s.product_id = p.id
                JOIN locations l ON s.location_id = l.id
                ORDER BY l.id, p.id
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Inventory(
                        rs.getLong("product_id"),
                        rs.getString("sku"),
                        rs.getString("product_name"),
                        rs.getLong("location_id"),
                        rs.getString("location_name"),
                        rs.getInt("on_hand"),
                        rs.getInt("reserved"),
                        rs.getInt("available"),
                        rs.getInt("reorder_level"),
                        rs.getBoolean("low_stock")
                )
        );
    }
}