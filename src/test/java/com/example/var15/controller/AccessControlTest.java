package com.example.var15.controller;

import com.example.var15.config.SecurityConfig;
import com.example.var15.service.IncomeTypeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {AdminController.class, HomeController.class})
@Import(SecurityConfig.class)
class AccessControlTest {
    @Autowired MockMvc mvc;
    @MockitoBean IncomeTypeService incomeTypeService;

    @Test
    @WithMockUser(roles = "USER")
    void adminPanel_forRoleUser_returns403() throws Exception {
        mvc.perform(get("/admin")).andExpect(status().isForbidden());
    }

    @Test
    void adminPanel_forAnonymous_redirectsToLogin() throws Exception {
        mvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminPanel_forAdmin_ok() throws Exception {
        mvc.perform(get("/admin"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin"));
    }

    @Test
    void homePage_isPublic() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(view().name("home"));
    }

    @Test
    void catalog_isPublic_andLoadsTypes() throws Exception {
        mvc.perform(get("/catalog"))
                .andExpect(status().isOk())
                .andExpect(view().name("catalog"))
                .andExpect(model().attributeExists("types"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void globalAttributes_presentForAuthenticatedUser() throws Exception {
        mvc.perform(get("/"))
                .andExpect(model().attribute("authed", true))
                .andExpect(model().attribute("roleUser", true))
                .andExpect(model().attribute("roleAdmin", false))
                .andExpect(model().attribute("currentUser", "user"));
    }

    @Test
    void globalAttributes_anonymous() throws Exception {
        mvc.perform(get("/"))
                .andExpect(model().attribute("authed", false))
                .andExpect(model().attribute("currentUser", ""));
    }
}
