package com.example.var15.controller;

import com.example.var15.config.SecurityConfig;
import com.example.var15.domain.AppUser;
import com.example.var15.domain.TaxResult;
import com.example.var15.domain.Taxpayer;
import com.example.var15.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaxCalculationController.class)
@Import(SecurityConfig.class)
class TaxCalculationControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean TaxCalculationService calcService;
    @MockitoBean TaxpayerService taxpayerService;
    @MockitoBean UserService userService;
    @MockitoBean TaxHistoryService historyService;

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void form_forUser_ok() throws Exception {
        mvc.perform(get("/tax-calculation"))
                .andExpect(status().isOk())
                .andExpect(view().name("tax-calculation"))
                .andExpect(model().attributeExists("form", "taxpayers"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void form_forAdmin_forbidden() throws Exception {
        mvc.perform(get("/tax-calculation")).andExpect(status().isForbidden());
    }

    @Test
    void form_forAnonymous_redirectsToLogin() throws Exception {
        mvc.perform(get("/tax-calculation"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void calculate_valid_showsResult_andSavesHistory() throws Exception {
        Taxpayer tp = new Taxpayer(1, "Иванов", "1234567890", 0);
        AppUser u = new AppUser();
        u.setId(7);
        TaxResult r = new TaxResult(tp, 2024, BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ZERO, BigDecimal.ONE);
        when(taxpayerService.getById(1)).thenReturn(tp);
        when(calcService.calculate(1, 2024)).thenReturn(r);
        when(userService.findByUsername("user")).thenReturn(u);

        mvc.perform(post("/tax-calculation").with(csrf())
                        .param("taxpayerId", "1").param("year", "2024"))
                .andExpect(status().isOk())
                .andExpect(view().name("tax-calculation"))
                .andExpect(model().attributeExists("result"));

        verify(historyService).save(u, r);
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void calculate_invalidYear_returnsValidationError() throws Exception {
        mvc.perform(post("/tax-calculation").with(csrf())
                        .param("taxpayerId", "1").param("year", "1800"))
                .andExpect(status().isOk())
                .andExpect(view().name("tax-calculation"))
                .andExpect(model().attributeHasFieldErrors("form", "year"))
                .andExpect(model().attributeDoesNotExist("result"));

        verifyNoInteractions(calcService);
        verify(historyService, never()).save(any(), any());
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void calculate_missingTaxpayer_returnsValidationError() throws Exception {
        mvc.perform(post("/tax-calculation").with(csrf()).param("year", "2024"))
                .andExpect(model().attributeHasFieldErrors("form", "taxpayerId"));
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void calculate_unknownTaxpayer_returnsFieldError() throws Exception {
        when(taxpayerService.getById(99)).thenReturn(null);

        mvc.perform(post("/tax-calculation").with(csrf())
                        .param("taxpayerId", "99").param("year", "2024"))
                .andExpect(model().attributeHasFieldErrors("form", "taxpayerId"));

        verify(historyService, never()).save(any(), any());
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void calculate_withoutCsrf_forbidden() throws Exception {
        mvc.perform(post("/tax-calculation").param("taxpayerId", "1").param("year", "2024"))
                .andExpect(status().isForbidden());
    }
}
