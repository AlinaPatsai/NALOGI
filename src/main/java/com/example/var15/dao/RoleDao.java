package com.example.var15.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleDao {
    private final JdbcTemplate jdbc;
    public RoleDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    public Integer findIdByName(String name) {
        List<Integer> l = jdbc.query("SELECT id FROM role WHERE name = ?",
                (rs, n) -> rs.getInt("id"), name);
        return l.isEmpty() ? null : l.get(0);
    }

    public void insert(String name) {
        jdbc.update("INSERT INTO role (name) VALUES (?)", name);
    }
}
