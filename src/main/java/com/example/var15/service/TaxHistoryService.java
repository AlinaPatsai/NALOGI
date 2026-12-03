package com.example.var15.service;

import com.example.var15.dao.TaxHistoryDao;
import com.example.var15.domain.AppUser;
import com.example.var15.domain.TaxHistory;
import com.example.var15.domain.TaxResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaxHistoryService {
    private final TaxHistoryDao dao;
    public TaxHistoryService(TaxHistoryDao dao) { this.dao = dao; }

    public void save(AppUser user, TaxResult r) {
        TaxHistory h = new TaxHistory();
        h.setUserId(user.getId());
        h.setTaxpayerId(r.getTaxpayer().getId());
        h.setCalcYear(r.getYear());
        h.setTotalIncome(r.getTotalIncome());
        h.setTotalTax(r.getTotalTax());
        h.setTotalDeductions(r.getTotalDeductions());
        h.setFinalTax(r.getFinalTax());
        dao.insert(h);
    }

    public List<TaxHistory> getForUser(int userId) { return dao.findByUser(userId); }
}
