package com.example.var15.service;

import com.example.var15.dao.DeductionDao;
import com.example.var15.dao.IncomeDao;
import com.example.var15.dao.IncomeTypeDao;
import com.example.var15.dao.TaxpayerDao;
import com.example.var15.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TaxCalculationService {
    private final TaxpayerDao taxpayerDao;
    private final IncomeDao incomeDao;
    private final IncomeTypeDao typeDao;
    private final DeductionDao deductionDao;

    public TaxCalculationService(TaxpayerDao taxpayerDao, IncomeDao incomeDao,
                                 IncomeTypeDao typeDao, DeductionDao deductionDao) {
        this.taxpayerDao = taxpayerDao;
        this.incomeDao = incomeDao;
        this.typeDao = typeDao;
        this.deductionDao = deductionDao;
    }

    @Transactional(readOnly = true)
    public TaxResult calculate(int taxpayerId, int year) {
        Taxpayer taxpayer = taxpayerDao.findById(taxpayerId);

        // налог = сумма дохода * ставка вида дохода / 100
        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalTax = BigDecimal.ZERO;
        for (Income i : incomeDao.findByTaxpayerAndYear(taxpayerId, year)) {
            IncomeType type = typeDao.findById(i.getIncomeTypeId());
            totalIncome = totalIncome.add(i.getAmount());
            totalTax = totalTax.add(i.getAmount().multiply(type.getTaxRate())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
        }

        BigDecimal totalDeductions = BigDecimal.ZERO;
        for (Deduction d : deductionDao.findByTaxpayerAndYear(taxpayerId, year)) {
            totalDeductions = totalDeductions.add(d.getAmount());
        }

        // итог не может быть отрицательным
        BigDecimal finalTax = totalTax.subtract(totalDeductions).max(BigDecimal.ZERO);
        return new TaxResult(taxpayer, year, totalIncome, totalTax, totalDeductions, finalTax);
    }
}