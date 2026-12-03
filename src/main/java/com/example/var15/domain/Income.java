package com.example.var15.domain;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class Income {
    private int id;

    @Min(value = 1, message = "Выберите налогоплательщика")
    private int taxpayerId;

    @Min(value = 1, message = "Выберите вид дохода")
    private int incomeTypeId;

    @NotNull(message = "Укажите сумму")
    @DecimalMin(value = "0.00", message = "Сумма не может быть отрицательной")
    @Digits(integer = 12, fraction = 2, message = "Не более 12 цифр до запятой и 2 после")
    private BigDecimal amount;

    @Min(value = 1990, message = "Год не может быть меньше 1990")
    @Max(value = 2100, message = "Год не может быть больше 2100")
    private int year;

    // только для отображения (из JOIN)
    private String taxpayerName;
    private String incomeTypeName;

    public Income() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTaxpayerId() { return taxpayerId; }
    public void setTaxpayerId(int taxpayerId) { this.taxpayerId = taxpayerId; }
    public int getIncomeTypeId() { return incomeTypeId; }
    public void setIncomeTypeId(int incomeTypeId) { this.incomeTypeId = incomeTypeId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }
    public String getIncomeTypeName() { return incomeTypeName; }
    public void setIncomeTypeName(String incomeTypeName) { this.incomeTypeName = incomeTypeName; }
}
