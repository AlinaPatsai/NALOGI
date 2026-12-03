package com.example.var15.controller;

import com.example.var15.service.IncomeTypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

//публ страницы
@Controller
public class HomeController {
    private final IncomeTypeService incomeTypeService;

    public HomeController(IncomeTypeService incomeTypeService) {
        this.incomeTypeService = incomeTypeService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    // каталогов доходов
    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("types", incomeTypeService.getAll());
        return "catalog";
    }
}
