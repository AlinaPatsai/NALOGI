package com.example.var15.controller;

import com.example.var15.config.SecurityConfig;
import com.example.var15.domain.AppUser;
import com.example.var15.domain.TaxHistory;
import com.example.var15.service.TaxHistoryService;
import com.example.var15.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CabinetController.class)
@Import(SecurityConfig.class)
class CabinetControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean UserService userService;
    @MockitoBean TaxHistoryService historyService;

    @Test
    @WithMockUser(username = "john", roles = "USER")
    void cabinet_showsUserAndHistory() throws Exception {
        AppUser u = new AppUser();
        u.setId(7);
        u.setUsername("john");
        when(userService.findByUsername("john")).thenReturn(u);
        when(historyService.getForUser(7)).thenReturn(List.of(new TaxHistory()));

        mvc.perform(get("/cabinet"))
                .andExpect(status().isOk())
                .andExpect(view().name("cabinet"))
                .andExpect(model().attribute("user", u))
                .andExpect(model().attribute("history", org.hamcrest.Matchers.hasSize(1)));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void cabinet_forAdmin_forbidden() throws Exception {
        mvc.perform(get("/cabinet")).andExpect(status().isForbidden());
    }

    @Test
    void cabinet_anonymous_redirectsToLogin() throws Exception {
        mvc.perform(get("/cabinet")).andExpect(status().is3xxRedirection());
    }
}
