package com.example.var15.service;

import com.example.var15.dao.IncomeTypeDao;
import com.example.var15.domain.IncomeType;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IncomeTypeService {
    private final IncomeTypeDao dao;
    public IncomeTypeService(IncomeTypeDao dao) { this.dao = dao; }

    public List<IncomeType> getAll() { return dao.findAll(); }
    public IncomeType getById(int id) { return dao.findById(id); }
    public void save(IncomeType t) { if (t.getId() == 0) dao.insert(t); else dao.update(t); }
    public void delete(int id) { dao.delete(id); }
}