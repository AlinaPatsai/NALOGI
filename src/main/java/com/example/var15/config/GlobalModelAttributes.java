package com.example.var15.config;

import org.springframework.security.authentication.AnonymousAuthenticationToken;//глобальный «советник» для всех контроллеров. Код в нём применяется к каждому контроллеру приложения.
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

//в модель каждой страницы данные о текущем пользователе (для шапки и меню
@ControllerAdvice//глобальный «советник» для всех контроллеров. Код в нём применяется к каждому контроллеру приложения.
public class GlobalModelAttributes {

    @ModelAttribute// метод автоматом выполнеятся перед каждым выбором
    public void addAuthInfo(Model model) {
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        boolean authed = a != null && a.isAuthenticated() && !(a instanceof AnonymousAuthenticationToken);
        boolean admin = authed && a.getAuthorities().stream()
                .anyMatch(x -> "ROLE_ADMIN".equals(x.getAuthority()));
        boolean user = authed && a.getAuthorities().stream()
                .anyMatch(x -> "ROLE_USER".equals(x.getAuthority()));
        model.addAttribute("authed", authed);
        model.addAttribute("roleAdmin", admin);
        model.addAttribute("roleUser", user);
        model.addAttribute("currentUser", authed ? a.getName() : "");
    }
}
