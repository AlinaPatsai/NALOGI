package com.example.var15.controller;

import com.example.var15.domain.Taxpayer;
import com.example.var15.service.TaxpayerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/taxpayers")
public class TaxpayerController {
    private final TaxpayerService service;

    public TaxpayerController(TaxpayerService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("taxpayers", service.getAll());
        return "taxpayers";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("taxpayer", new Taxpayer());
        return "taxpayer-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("taxpayer", service.getById(id));
        return "taxpayer-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("taxpayer") Taxpayer taxpayer, BindingResult result) {
        if (!result.hasFieldErrors("inn") && service.isInnTaken(taxpayer.getInn(), taxpayer.getId())) {
            result.rejectValue("inn", "duplicate", "Налогоплательщик с таким ИНН уже существует");
        }
        if (result.hasErrors()) {
            return "taxpayer-form";
        }
        service.save(taxpayer);
        return "redirect:/taxpayers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/taxpayers";
    }
}
