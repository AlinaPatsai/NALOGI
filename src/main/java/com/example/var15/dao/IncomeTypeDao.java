package com.example.var15.dao;

import com.example.var15.domain.IncomeType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class IncomeTypeDao {
    private final JdbcTemplate jdbc;
    public IncomeTypeDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<IncomeType> mapper = (rs, i) -> new IncomeType(
            rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("tax_rate"));

    public List<IncomeType> findAll() {
        return jdbc.query("SELECT * FROM income_type ORDER BY id", mapper);
    }
    public IncomeType findById(int id) {
        List<IncomeType> l = jdbc.query("SELECT * FROM income_type WHERE id = ?", mapper, id);
        return l.isEmpty() ? null : l.get(0);
    }
    public void insert(IncomeType t) {
        jdbc.update("INSERT INTO income_type (name, tax_rate) VALUES (?, ?)", t.getName(), t.getTaxRate());
    }
    public void update(IncomeType t) {
        jdbc.update("UPDATE income_type SET name = ?, tax_rate = ? WHERE id = ?",
                t.getName(), t.getTaxRate(), t.getId());
    }
    public void delete(int id) { jdbc.update("DELETE FROM income_type WHERE id = ?", id); }
}