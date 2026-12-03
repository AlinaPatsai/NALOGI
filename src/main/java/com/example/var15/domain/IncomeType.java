package com.example.var15.domain;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class IncomeType {
    private int id;

    @NotBlank(message = "Название обязательно")
    @Size(max = 100, message = "Название не длиннее 100 символов")
    private String name;

    @NotNull(message = "Укажите ставку")
    @DecimalMin(value = "0.00", message = "Ставка не может быть отрицательной")
    @DecimalMax(value = "100.00", message = "Ставка не может быть больше 100%")
    private BigDecimal taxRate;

    public IncomeType() {}
    public IncomeType(int id, String name, BigDecimal taxRate) {
        this.id = id; this.name = name; this.taxRate = taxRate;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) { this.taxRate = taxRate; }
}
