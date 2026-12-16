package com.stockflow.repository;

import com.stockflow.dto.ProductRequest;
import java.util.Optional;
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

        return jdbcTemplate.query(sql, (rs, rowNum) -> new Product(
                rs.getLong("id"),
                rs.getString("sku"),
                rs.getString("name"),
                rs.getString("category"),
                rs.getBigDecimal("price"),
                rs.getInt("reorder_level")));
    }

    public Optional<Product> findById(Long id) {

        String sql = """
                SELECT id, sku, name, category,
                       price, reorder_level
                FROM products
                WHERE id = ?
                """;

        List<Product> products = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Product(
                        rs.getLong("id"),
                        rs.getString("sku"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getBigDecimal("price"),
                        rs.getInt("reorder_level")),
                id);

        return products.stream().findFirst();
    }

    public Product create(ProductRequest request) {

        String sql = """
                INSERT INTO products
                    (sku, name, category, price, reorder_level)
                VALUES (?, ?, ?, ?, ?)
                RETURNING id, sku, name, category,
                          price, reorder_level
                """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> new Product(
                        rs.getLong("id"),
                        rs.getString("sku"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getBigDecimal("price"),
                        rs.getInt("reorder_level")),
                request.sku(),
                request.name(),
                request.category(),
                request.price(),
                request.reorderLevel());
    }

    public Optional<Product> update(Long id, ProductRequest request) {

        String sql = """
                UPDATE products
                SET sku = ?,
                    name = ?,
                    category = ?,
                    price = ?,
                    reorder_level = ?
                WHERE id = ?
                RETURNING id, sku, name, category,
                          price, reorder_level
                """;

        List<Product> products = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Product(
                        rs.getLong("id"),
                        rs.getString("sku"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getBigDecimal("price"),
                        rs.getInt("reorder_level")),
                request.sku(),
                request.name(),
                request.category(),
                request.price(),
                request.reorderLevel(),
                id);

        return products.stream().findFirst();
    }

    public boolean delete(Long id) {
        String sql = "DELETE FROM products WHERE id = ?";

        return jdbcTemplate.update(sql, id) > 0;
    }
}