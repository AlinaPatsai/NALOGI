package com.example.var15.domain;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class Deduction {
    private int id;

    @Min(value = 1, message = "Выберите налогоплательщика")
    private int taxpayerId;

    @NotBlank(message = "Укажите вид вычета")
    @Size(max = 100, message = "Вид вычета не длиннее 100 символов")
    private String kind;

    @NotNull(message = "Укажите сумму")
    @DecimalMin(value = "0.00", message = "Сумма не может быть отрицательной")
    @Digits(integer = 12, fraction = 2, message = "Не более 12 цифр до запятой и 2 после")
    private BigDecimal amount;

    @Min(value = 1990, message = "Год не может быть меньше 1990")
    @Max(value = 2100, message = "Год не может быть больше 2100")
    private int year;

    private String taxpayerName;

    public Deduction() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTaxpayerId() { return taxpayerId; }
    public void setTaxpayerId(int taxpayerId) { this.taxpayerId = taxpayerId; }
    public String getKind() { return kind; }
    public void setKind(String kind) { this.kind = kind; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }
}
