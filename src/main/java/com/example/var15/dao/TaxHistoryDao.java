package com.example.var15.dao;

import com.example.var15.domain.TaxHistory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaxHistoryDao {
    private final JdbcTemplate jdbc;
    public TaxHistoryDao(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    private final RowMapper<TaxHistory> mapper = (rs, n) -> {
        TaxHistory h = new TaxHistory();
        h.setId(rs.getInt("id"));
        h.setUserId(rs.getInt("user_id"));
        h.setTaxpayerId(rs.getInt("taxpayer_id"));
        h.setTaxpayerName(rs.getString("taxpayer_name"));
        h.setCalcYear(rs.getInt("calc_year"));
        h.setTotalIncome(rs.getBigDecimal("total_income"));
        h.setTotalTax(rs.getBigDecimal("total_tax"));
        h.setTotalDeductions(rs.getBigDecimal("total_deductions"));
        h.setFinalTax(rs.getBigDecimal("final_tax"));
        h.setCreatedAt(rs.getTimestamp("created_at"));
        return h;
    };

    public List<TaxHistory> findByUser(int userId) {
        return jdbc.query("""
            SELECT h.id, h.user_id, h.taxpayer_id, t.full_name AS taxpayer_name, h.calc_year,
                   h.total_income, h.total_tax, h.total_deductions, h.final_tax, h.created_at
            FROM tax_history h JOIN taxpayer t ON t.id = h.taxpayer_id
            WHERE h.user_id = ?
            ORDER BY h.created_at DESC, h.id DESC
            """, mapper, userId);
    }

    public void insert(TaxHistory h) {
        jdbc.update("""
            INSERT INTO tax_history (user_id, taxpayer_id, calc_year, total_income, total_tax, total_deductions, final_tax)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """, h.getUserId(), h.getTaxpayerId(), h.getCalcYear(),
                h.getTotalIncome(), h.getTotalTax(), h.getTotalDeductions(), h.getFinalTax());
    }
}
