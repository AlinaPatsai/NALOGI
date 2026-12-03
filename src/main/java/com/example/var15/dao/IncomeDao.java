package com.example.var15.dao;

import com.example.var15.domain.Income;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class IncomeDao {
    private final JdbcTemplate jdbc;
    public IncomeDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static final String SELECT = """
        SELECT i.id, i.taxpayer_id, i.income_type_id, i.amount, i.year,
               t.full_name AS taxpayer_name, it.name AS income_type_name
        FROM income i
        JOIN taxpayer t     ON t.id  = i.taxpayer_id
        JOIN income_type it ON it.id = i.income_type_id
        """;

    private final RowMapper<Income> mapper = (rs, n) -> {
        Income i = new Income();
        i.setId(rs.getInt("id"));
        i.setTaxpayerId(rs.getInt("taxpayer_id"));
        i.setIncomeTypeId(rs.getInt("income_type_id"));
        i.setAmount(rs.getBigDecimal("amount"));
        i.setYear(rs.getInt("year"));
        i.setTaxpayerName(rs.getString("taxpayer_name"));
        i.setIncomeTypeName(rs.getString("income_type_name"));
        return i;
    };

    public List<Income> findAll() { return jdbc.query(SELECT + " ORDER BY i.id", mapper); }

    public Income findById(int id) {
        List<Income> l = jdbc.query(SELECT + " WHERE i.id = ?", mapper, id);
        return l.isEmpty() ? null : l.get(0);
    }

    // НОВЫЙ МЕТОД: доходы одного налогоплательщика за год
    public List<Income> findByTaxpayerAndYear(int taxpayerId, int year) {
        return jdbc.query(SELECT + " WHERE i.taxpayer_id = ? AND i.year = ?", mapper, taxpayerId, year);
    }

    public void insert(Income i) {
        jdbc.update("INSERT INTO income (taxpayer_id, income_type_id, amount, year) VALUES (?, ?, ?, ?)",
                i.getTaxpayerId(), i.getIncomeTypeId(), i.getAmount(), i.getYear());
    }
    public void update(Income i) {
        jdbc.update("UPDATE income SET taxpayer_id = ?, income_type_id = ?, amount = ?, year = ? WHERE id = ?",
                i.getTaxpayerId(), i.getIncomeTypeId(), i.getAmount(), i.getYear(), i.getId());
    }
    public void delete(int id) { jdbc.update("DELETE FROM income WHERE id = ?", id); }
}