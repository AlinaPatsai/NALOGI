package com.example.var15.domain;

import java.math.BigDecimal;

public class TaxResult {
    private Taxpayer taxpayer;
    private int year;
    private BigDecimal totalIncome;
    private BigDecimal totalTax;
    private BigDecimal totalDeductions;
    private BigDecimal finalTax;

    public TaxResult(Taxpayer taxpayer, int year, BigDecimal totalIncome,
                     BigDecimal totalTax, BigDecimal totalDeductions, BigDecimal finalTax) {
        this.taxpayer = taxpayer;
        this.year = year;
        this.totalIncome = totalIncome;
        this.totalTax = totalTax;
        this.totalDeductions = totalDeductions;
        this.finalTax = finalTax;
    }

    public Taxpayer getTaxpayer() { return taxpayer; }
    public int getYear() { return year; }
    public BigDecimal getTotalIncome() { return totalIncome; }
    public BigDecimal getTotalTax() { return totalTax; }
    public BigDecimal getTotalDeductions() { return totalDeductions; }
    public BigDecimal getFinalTax() { return finalTax; }
}