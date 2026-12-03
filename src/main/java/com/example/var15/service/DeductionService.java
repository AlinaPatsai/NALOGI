package com.example.var15.service;

import com.example.var15.dao.DeductionDao;
import com.example.var15.domain.Deduction;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeductionService {
    private final DeductionDao dao;
    public DeductionService(DeductionDao dao) { this.dao = dao; }

    public List<Deduction> getAll() { return dao.findAll(); }
    public Deduction getById(int id) { return dao.findById(id); }
    public void save(Deduction d) { if (d.getId() == 0) dao.insert(d); else dao.update(d); }
    public void delete(int id) { dao.delete(id); }
}