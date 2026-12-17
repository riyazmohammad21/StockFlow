package com.stockflow.repository;

import java.util.Optional;
import com.stockflow.model.Inventory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InventoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public InventoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String BASE_SQL = """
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
            """;

    private static final RowMapper<Inventory> INVENTORY_MAPPER = (rs, rowNum) -> new Inventory(
            rs.getLong("product_id"),
            rs.getString("sku"),
            rs.getString("product_name"),
            rs.getLong("location_id"),
            rs.getString("location_name"),
            rs.getInt("on_hand"),
            rs.getInt("reserved"),
            rs.getInt("available"),
            rs.getInt("reorder_level"),
            rs.getBoolean("low_stock"));

    public List<Inventory> findAll() {
        return jdbcTemplate.query(
                BASE_SQL + " ORDER BY l.id, p.id",
                INVENTORY_MAPPER);
    }

    public List<Inventory> findByLocationId(Long locationId) {
        return jdbcTemplate.query(
                BASE_SQL + " WHERE s.location_id = ? ORDER BY p.id",
                INVENTORY_MAPPER,
                locationId);
    }

    public List<Inventory> findLowStock() {
        return jdbcTemplate.query(
                BASE_SQL + """
                        WHERE s.on_hand - s.reserved <= p.reorder_level
                        ORDER BY l.id, p.id
                        """,
                INVENTORY_MAPPER);
    }

    public Optional<Inventory> findByProductAndLocation(
            Long productId, Long locationId) {

        return jdbcTemplate.query(
                BASE_SQL + """
                        WHERE s.product_id = ?
                        AND s.location_id = ?
                        """,
                INVENTORY_MAPPER,
                productId,
                locationId).stream().findFirst();
    }

    public void initializeStock(Long productId, Long locationId) {

        String sql = """
                INSERT INTO stock
                    (product_id, location_id, on_hand, reserved)
                SELECT p.id, l.id, 0, 0
                FROM products p
                CROSS JOIN locations l
                WHERE p.id = ? AND l.id = ?
                ON CONFLICT (product_id, location_id)
                DO NOTHING
                """;

        jdbcTemplate.update(sql, productId, locationId);
    }

    public boolean adjustStock(
            Long productId, Long locationId, int quantityDelta) {

        String sql = """
                UPDATE stock
                SET on_hand = (on_hand::bigint + ?)::integer
                WHERE product_id = ?
                  AND location_id = ?
                  AND (on_hand::bigint + ?)
                      BETWEEN reserved AND 2147483647
                """;

        int updated = jdbcTemplate.update(
                sql,
                quantityDelta,
                productId,
                locationId,
                quantityDelta);

        return updated == 1;
    }
}