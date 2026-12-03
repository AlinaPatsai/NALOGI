package com.example.var15.service;

import com.example.var15.dao.DeductionDao;
import com.example.var15.dao.IncomeDao;
import com.example.var15.dao.IncomeTypeDao;
import com.example.var15.dao.TaxpayerDao;
import com.example.var15.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaxCalculationServiceTest {
    @Mock TaxpayerDao taxpayerDao;
    @Mock IncomeDao incomeDao;
    @Mock IncomeTypeDao typeDao;
    @Mock DeductionDao deductionDao;
    @InjectMocks TaxCalculationService service;

    private Income income(int typeId, String amount) {
        Income i = new Income();
        i.setIncomeTypeId(typeId);
        i.setAmount(new BigDecimal(amount));
        return i;
    }

    private Deduction deduction(String amount) {
        Deduction d = new Deduction();
        d.setAmount(new BigDecimal(amount));
        return d;
    }

    @Test
    @DisplayName("Налог = сумма * ставка / 100, вычеты вычитаются")
    void calculate_sumsIncomesAndSubtractsDeductions() {
        Taxpayer tp = new Taxpayer(1, "Иванов Иван", "1234567890", 0);
        when(taxpayerDao.findById(1)).thenReturn(tp);
        when(incomeDao.findByTaxpayerAndYear(1, 2024))
                .thenReturn(List.of(income(1, "100000.00"), income(2, "50000.00")));
        when(typeDao.findById(1)).thenReturn(new IncomeType(1, "Зарплата", new BigDecimal("13")));
        when(typeDao.findById(2)).thenReturn(new IncomeType(2, "Аренда", new BigDecimal("15")));
        when(deductionDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of(deduction("2000.00")));

        TaxResult r = service.calculate(1, 2024);

        assertEquals(0, new BigDecimal("150000.00").compareTo(r.getTotalIncome()));
        assertEquals(0, new BigDecimal("20500.00").compareTo(r.getTotalTax()));   // 13000 + 7500
        assertEquals(0, new BigDecimal("2000.00").compareTo(r.getTotalDeductions()));
        assertEquals(0, new BigDecimal("18500.00").compareTo(r.getFinalTax()));
        assertEquals(2024, r.getYear());
        assertEquals(tp, r.getTaxpayer());
    }

    @Test
    @DisplayName("Итоговый налог не уходит в минус, если вычеты больше налога")
    void calculate_finalTaxNeverNegative() {
        when(taxpayerDao.findById(1)).thenReturn(new Taxpayer(1, "Петров", "1234567890", 2));
        when(incomeDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of(income(1, "10000.00")));
        when(typeDao.findById(1)).thenReturn(new IncomeType(1, "Зарплата", new BigDecimal("13")));
        when(deductionDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of(deduction("5000.00")));

        TaxResult r = service.calculate(1, 2024);

        assertEquals(0, BigDecimal.ZERO.compareTo(r.getFinalTax()));
        assertEquals(0, new BigDecimal("1300.00").compareTo(r.getTotalTax()));
    }

    @Test
    @DisplayName("Нет доходов и вычетов — все суммы равны нулю")
    void calculate_noData_allZero() {
        when(taxpayerDao.findById(1)).thenReturn(new Taxpayer(1, "Сидоров", "1234567890", 0));
        when(incomeDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of());
        when(deductionDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of());

        TaxResult r = service.calculate(1, 2024);

        assertEquals(0, BigDecimal.ZERO.compareTo(r.getTotalIncome()));
        assertEquals(0, BigDecimal.ZERO.compareTo(r.getFinalTax()));
    }

    @Test
    @DisplayName("Округление налога HALF_UP до 2 знаков")
    void calculate_roundsHalfUp() {
        when(taxpayerDao.findById(1)).thenReturn(new Taxpayer(1, "Сидоров", "1234567890", 0));
        when(incomeDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of(income(1, "100.05")));
        when(typeDao.findById(1)).thenReturn(new IncomeType(1, "Зарплата", new BigDecimal("13")));
        when(deductionDao.findByTaxpayerAndYear(1, 2024)).thenReturn(List.of());

        // 100.05 * 13 / 100 = 13.0065 -> 13.01
        assertEquals(0, new BigDecimal("13.01").compareTo(service.calculate(1, 2024).getTotalTax()));
    }
}
