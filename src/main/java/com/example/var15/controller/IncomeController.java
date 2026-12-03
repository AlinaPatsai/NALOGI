package com.example.var15.controller;

import com.example.var15.domain.Income;
import com.example.var15.service.IncomeService;
import com.example.var15.service.IncomeTypeService;
import com.example.var15.service.TaxpayerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/incomes")
public class IncomeController {
    private final IncomeService service;
    private final TaxpayerService taxpayerService;
    private final IncomeTypeService typeService;

    public IncomeController(IncomeService service, TaxpayerService taxpayerService,
                            IncomeTypeService typeService) {
        this.service = service;
        this.taxpayerService = taxpayerService;
        this.typeService = typeService;
    }

    private void fillLists(Model model) {
        model.addAttribute("taxpayers", taxpayerService.getAll());
        model.addAttribute("types", typeService.getAll());
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("incomes", service.getAll());
        return "incomes";
    }
    @GetMapping("/new")
    public String newForm(Model model) {
        Income x = new Income();
        x.setYear(java.time.LocalDate.now().getYear());
        model.addAttribute("income", x);
        fillLists(model);
        return "income-form";
    }
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("income", service.getById(id));
        fillLists(model);
        return "income-form";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("income") Income income, BindingResult result, Model model) {
        if (result.hasErrors()) {
            fillLists(model);          // списки нужны для повторного показа формы
            return "income-form";
        }
        service.save(income);
        return "redirect:/incomes";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/incomes";
    }
}
