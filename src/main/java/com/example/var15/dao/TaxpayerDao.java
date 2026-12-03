package com.example.var15.dao;

import com.example.var15.domain.Taxpayer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TaxpayerDao {
    private final JdbcTemplate jdbc;
    public TaxpayerDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    private final RowMapper<Taxpayer> mapper = (rs, i) -> new Taxpayer(
            rs.getInt("id"),
            rs.getString("full_name"),
            rs.getString("inn"),
            rs.getInt("children"));
    public List<Taxpayer> findAll() {
        return jdbc.query("SELECT * FROM taxpayer ORDER BY id", mapper);
    }
    public Taxpayer findById(int id) {
        List<Taxpayer> list = jdbc.query("SELECT * FROM taxpayer WHERE id = ?", mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }
    // НОВЫЙ МЕТОД (ЛР3): занят ли ИНН другим налогоплательщиком
    public boolean existsByInnExceptId(String inn, int exceptId) {
        Integer c = jdbc.queryForObject(
                "SELECT COUNT(*) FROM taxpayer WHERE inn = ? AND id <> ?", Integer.class, inn, exceptId);
        return c != null && c > 0;
    }
    public void insert(Taxpayer t) {
        jdbc.update("INSERT INTO taxpayer (full_name, inn, children) VALUES (?, ?, ?)",
                t.getFullName(), t.getInn(), t.getChildren());
    }
    public void update(Taxpayer t) {
        jdbc.update("UPDATE taxpayer SET full_name = ?, inn = ?, children = ? WHERE id = ?",
                t.getFullName(), t.getInn(), t.getChildren(), t.getId());
    }
    public void delete(int id) {
        jdbc.update("DELETE FROM taxpayer WHERE id = ?", id);
    }
}
