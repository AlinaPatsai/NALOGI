package com.example.var15.service;

import com.example.var15.dao.TaxpayerDao;
import com.example.var15.domain.Taxpayer;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaxpayerService {
    private final TaxpayerDao dao;
    public TaxpayerService(TaxpayerDao dao) {
        this.dao = dao;
    }
    public List<Taxpayer> getAll() { return dao.findAll(); }
    public Taxpayer getById(int id) { return dao.findById(id); }
    public boolean isInnTaken(String inn, int exceptId) { return dao.existsByInnExceptId(inn, exceptId); }
    public void save(Taxpayer t) {
        if (t.getId() == 0) {
            dao.insert(t);
        } else {
            dao.update(t);
        }
    }
    public void delete(int id) { dao.delete(id); }
}
