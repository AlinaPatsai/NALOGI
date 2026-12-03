package com.example.var15.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Taxpayer {
    private int id;

    @NotBlank(message = "ФИО обязательно")
    @Size(min = 2, max = 150, message = "ФИО должно быть от 2 до 150 символов")
    private String fullName;

    @NotBlank(message = "ИНН обязателен")
    @Pattern(regexp = "^(\\d{10}|\\d{12})$", message = "ИНН должен состоять из 10 или 12 цифр")
    private String inn;

    @Min(value = 0, message = "Количество детей не может быть отрицательным")
    @Max(value = 30, message = "Слишком большое количество детей")
    private int children;

    public Taxpayer() {}
    public Taxpayer(int id, String fullName, String inn, int children) {
        this.id = id;
        this.fullName = fullName;
        this.inn = inn;
        this.children = children;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getInn() { return inn; }
    public void setInn(String inn) { this.inn = inn; }
    public int getChildren() { return children; }
    public void setChildren(int children) { this.children = children; }
}
