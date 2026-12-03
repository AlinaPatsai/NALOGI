package com.example.var15.controller;

import com.example.var15.domain.IncomeType;
import com.example.var15.service.IncomeTypeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/income-types")
public class IncomeTypeController {
    private final IncomeTypeService service;
    public IncomeTypeController(IncomeTypeService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("types", service.getAll());
        return "income-types";
    }
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("type", new IncomeType());
        return "income-type-form";
    }
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("type", service.getById(id));
        return "income-type-form";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("type") IncomeType type, BindingResult result) {
        if (result.hasErrors()) {
            return "income-type-form";
        }
        service.save(type);
        return "redirect:/income-types";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/income-types";
    }
}
