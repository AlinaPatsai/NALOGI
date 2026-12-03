package com.example.var15.dao;

import com.example.var15.domain.Deduction;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class DeductionDao {
    private final JdbcTemplate jdbc;
    public DeductionDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private static final String SELECT = """
        SELECT d.id, d.taxpayer_id, d.kind, d.amount, d.year, t.full_name AS taxpayer_name
        FROM deduction d JOIN taxpayer t ON t.id = d.taxpayer_id
        """;

    private final RowMapper<Deduction> mapper = (rs, n) -> {
        Deduction d = new Deduction();
        d.setId(rs.getInt("id"));
        d.setTaxpayerId(rs.getInt("taxpayer_id"));
        d.setKind(rs.getString("kind"));
        d.setAmount(rs.getBigDecimal("amount"));
        d.setYear(rs.getInt("year"));
        d.setTaxpayerName(rs.getString("taxpayer_name"));
        return d;
    };

    public List<Deduction> findAll() { return jdbc.query(SELECT + " ORDER BY d.id", mapper); }

    public Deduction findById(int id) {
        List<Deduction> l = jdbc.query(SELECT + " WHERE d.id = ?", mapper, id);
        return l.isEmpty() ? null : l.get(0);
    }


    public List<Deduction> findByTaxpayerAndYear(int taxpayerId, int year) {
        return jdbc.query(SELECT + " WHERE d.taxpayer_id = ? AND d.year = ?", mapper, taxpayerId, year);
    }

    public void insert(Deduction d) {
        jdbc.update("INSERT INTO deduction (taxpayer_id, kind, amount, year) VALUES (?, ?, ?, ?)",
                d.getTaxpayerId(), d.getKind(), d.getAmount(), d.getYear());
    }
    public void update(Deduction d) {
        jdbc.update("UPDATE deduction SET taxpayer_id = ?, kind = ?, amount = ?, year = ? WHERE id = ?",
                d.getTaxpayerId(), d.getKind(), d.getAmount(), d.getYear(), d.getId());
    }
    public void delete(int id) { jdbc.update("DELETE FROM deduction WHERE id = ?", id); }
}