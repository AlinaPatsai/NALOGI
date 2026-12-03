package com.example.var15.controller;

import com.example.var15.domain.AppUser;
import com.example.var15.domain.TaxCalcForm;
import com.example.var15.domain.TaxResult;
import com.example.var15.service.TaxCalculationService;
import com.example.var15.service.TaxHistoryService;
import com.example.var15.service.TaxpayerService;
import com.example.var15.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;

// расчёт налога + запись в историю
@Controller
@RequestMapping("/tax-calculation")
public class TaxCalculationController {
    private final TaxCalculationService service;
    private final TaxpayerService taxpayerService;
    private final UserService userService;
    private final TaxHistoryService historyService;

    public TaxCalculationController(TaxCalculationService service, TaxpayerService taxpayerService,
                                    UserService userService, TaxHistoryService historyService) {
        this.service = service;
        this.taxpayerService = taxpayerService;
        this.userService = userService;
        this.historyService = historyService;
    }

    @GetMapping
    public String form(Model model) {
        TaxCalcForm form = new TaxCalcForm();
        form.setYear(LocalDate.now().getYear());
        model.addAttribute("form", form);
        model.addAttribute("taxpayers", taxpayerService.getAll());
        return "tax-calculation";
    }

    @PostMapping
    public String calculate(@Valid @ModelAttribute("form") TaxCalcForm form, BindingResult result,
                            Principal principal, Model model) {
        model.addAttribute("taxpayers", taxpayerService.getAll());
        if (!result.hasFieldErrors("taxpayerId") && taxpayerService.getById(form.getTaxpayerId()) == null) {
            result.rejectValue("taxpayerId", "notfound", "Налогоплательщик не найден");
        }
        if (result.hasErrors()) {
            return "tax-calculation";
        }
        TaxResult r = service.calculate(form.getTaxpayerId(), form.getYear());
        AppUser user = userService.findByUsername(principal.getName());
        historyService.save(user, r);
        model.addAttribute("result", r);
        return "tax-calculation";
    }
}
