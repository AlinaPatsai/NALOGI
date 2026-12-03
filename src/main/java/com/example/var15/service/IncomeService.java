package com.example.var15.service;

import com.example.var15.dao.IncomeDao;
import com.example.var15.domain.Income;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IncomeService {
    private final IncomeDao dao;
    public IncomeService(IncomeDao dao) { this.dao = dao; }

    public List<Income> getAll() { return dao.findAll(); }
    public Income getById(int id) { return dao.findById(id); }
    public void save(Income i) { if (i.getId() == 0) dao.insert(i); else dao.update(i); }
    public void delete(int id) { dao.delete(id); }
}