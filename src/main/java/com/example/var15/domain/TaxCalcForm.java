package com.example.var15.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class TaxCalcForm {

    @NotNull(message = "Выберите налогоплательщика")
    private Integer taxpayerId;

    @NotNull(message = "Укажите год")
    @Min(value = 1990, message = "Год не может быть меньше 1990")
    @Max(value = 2100, message = "Год не может быть больше 2100")
    private Integer year;

    public Integer getTaxpayerId() { return taxpayerId; }
    public void setTaxpayerId(Integer taxpayerId) { this.taxpayerId = taxpayerId; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}
