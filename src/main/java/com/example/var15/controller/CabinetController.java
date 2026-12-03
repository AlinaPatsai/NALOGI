package com.example.var15.controller;

import com.example.var15.domain.AppUser;
import com.example.var15.service.TaxHistoryService;
import com.example.var15.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;


@Controller
public class CabinetController {
    private final UserService userService;
    private final TaxHistoryService historyService;

    public CabinetController(UserService userService, TaxHistoryService historyService) {
        this.userService = userService;
        this.historyService = historyService;
    }

    @GetMapping("/cabinet")
    public String cabinet(Principal principal, Model model) {
        AppUser user = userService.findByUsername(principal.getName());
        model.addAttribute("user", user);
        model.addAttribute("history", historyService.getForUser(user.getId()));
        return "cabinet";
    }
}
