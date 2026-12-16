package com.stockflow.repository;

import com.stockflow.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> findAll() {

        String sql = """
            SELECT id, sku, name, category,
                   price, reorder_level
            FROM products
            ORDER BY id
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
            new Product(
                rs.getLong("id"),
                rs.getString("sku"),
                rs.getString("name"),
                rs.getString("category"),
                rs.getBigDecimal("price"),
                rs.getInt("reorder_level")
            )
        );
    }
}