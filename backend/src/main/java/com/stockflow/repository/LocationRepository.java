package com.stockflow.repository;

import com.stockflow.model.Location;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LocationRepository {

    private final JdbcTemplate jdbcTemplate;

    public LocationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Location> findAll() {
        String sql = """
                SELECT id, name
                FROM locations
                ORDER BY id
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Location(
                        rs.getLong("id"),
                        rs.getString("name")
                )
        );
    }
}