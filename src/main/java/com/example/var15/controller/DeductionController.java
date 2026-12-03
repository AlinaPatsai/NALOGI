package com.example.var15.controller;

import com.example.var15.domain.Deduction;
import com.example.var15.service.DeductionService;
import com.example.var15.service.TaxpayerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller //контроллер для ловли http запроса в спринге
@RequestMapping("/deductions")
public class DeductionController {
    private final DeductionService service;
    private final TaxpayerService taxpayerService;

    public DeductionController(DeductionService service, TaxpayerService taxpayerService) {
        this.service = service;
        this.taxpayerService = taxpayerService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("deductions", service.getAll());
        return "deductions";
    }
    @GetMapping("/new")
    public String newForm(Model model) {
        Deduction x = new Deduction();
        x.setYear(java.time.LocalDate.now().getYear());
        model.addAttribute("deduction", x);
        model.addAttribute("taxpayers", taxpayerService.getAll());
        return "deduction-form";
    }
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("deduction", service.getById(id));
        model.addAttribute("taxpayers", taxpayerService.getAll());
        return "deduction-form";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("deduction") Deduction deduction,
                       BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("taxpayers", taxpayerService.getAll());
            return "deduction-form";
        }
        service.save(deduction);
        return "redirect:/deductions";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/deductions";
    }
}
