package com.example.var15.dao;

import com.example.var15.domain.AppUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {
    private final JdbcTemplate jdbc;
    public UserDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static final String SELECT = """
        SELECT u.id, u.username, u.email, u.password_hash, u.role_id, r.name AS role_name
        FROM app_user u JOIN role r ON r.id = u.role_id
        """;

    private final RowMapper<AppUser> mapper = (rs, n) -> {
        AppUser u = new AppUser();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setRoleId(rs.getInt("role_id"));
        u.setRoleName(rs.getString("role_name"));
        return u;
    };

    public AppUser findByUsername(String username) {
        List<AppUser> l = jdbc.query(SELECT + " WHERE LOWER(u.username) = LOWER(?)", mapper, username);
        return l.isEmpty() ? null : l.get(0);
    }

    public boolean existsByUsername(String username) {
        Integer c = jdbc.queryForObject(
                "SELECT COUNT(*) FROM app_user WHERE LOWER(username) = LOWER(?)", Integer.class, username);
        return c != null && c > 0;
    }

    public boolean existsByEmail(String email) {
        Integer c = jdbc.queryForObject(
                "SELECT COUNT(*) FROM app_user WHERE LOWER(email) = LOWER(?)", Integer.class, email);
        return c != null && c > 0;
    }

    public void insert(String username, String email, String passwordHash, int roleId) {
        jdbc.update("INSERT INTO app_user (username, email, password_hash, role_id) VALUES (?, ?, ?, ?)",
                username, email, passwordHash, roleId);
    }
}
