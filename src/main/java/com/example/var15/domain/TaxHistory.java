package com.example.var15.domain;

import java.math.BigDecimal;
import java.sql.Timestamp;

//запись истории
public class TaxHistory {
    private int id;
    private int userId;
    private int taxpayerId;
    private String taxpayerName;
    private int calcYear;
    private BigDecimal totalIncome;
    private BigDecimal totalTax;
    private BigDecimal totalDeductions;
    private BigDecimal finalTax;
    private Timestamp createdAt;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getTaxpayerId() { return taxpayerId; }
    public void setTaxpayerId(int taxpayerId) { this.taxpayerId = taxpayerId; }
    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }
    public int getCalcYear() { return calcYear; }
    public void setCalcYear(int calcYear) { this.calcYear = calcYear; }
    public BigDecimal getTotalIncome() { return totalIncome; }
    public void setTotalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; }
    public BigDecimal getTotalTax() { return totalTax; }
    public void setTotalTax(BigDecimal totalTax) { this.totalTax = totalTax; }
    public BigDecimal getTotalDeductions() { return totalDeductions; }
    public void setTotalDeductions(BigDecimal totalDeductions) { this.totalDeductions = totalDeductions; }
    public BigDecimal getFinalTax() { return finalTax; }
    public void setFinalTax(BigDecimal finalTax) { this.finalTax = finalTax; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
