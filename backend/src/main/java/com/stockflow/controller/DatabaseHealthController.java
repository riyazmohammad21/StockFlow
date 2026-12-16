package com.stockflow.controller;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseHealthController {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseHealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/health/database")
    public Map<String, Object> checkDatabase() {

        Long productCount = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM products",
            Long.class
        );

        return Map.of(
            "database", "CONNECTED",
            "productCount", productCount
        );
    }
}