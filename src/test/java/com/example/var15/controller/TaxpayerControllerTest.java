package com.example.var15.controller;

import com.example.var15.config.SecurityConfig;
import com.example.var15.domain.Taxpayer;
import com.example.var15.service.TaxpayerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaxpayerController.class)
@Import(SecurityConfig.class)
class TaxpayerControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean TaxpayerService service;

    @Test
    @WithMockUser(roles = "ADMIN")
    void list_forAdmin_showsTaxpayers() throws Exception {
        when(service.getAll()).thenReturn(List.of(new Taxpayer(1, "Иванов", "1234567890", 0)));
        mvc.perform(get("/taxpayers"))
                .andExpect(status().isOk())
                .andExpect(view().name("taxpayers"))
                .andExpect(model().attributeExists("taxpayers"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void list_forUser_forbidden() throws Exception {
        mvc.perform(get("/taxpayers")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void save_valid_redirectsAndSaves() throws Exception {
        mvc.perform(post("/taxpayers/save").with(csrf())
                        .param("fullName", "Иванов Иван")
                        .param("inn", "1234567890")
                        .param("children", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/taxpayers"));
        verify(service).save(any(Taxpayer.class));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void save_invalidInn_returnsFormWithErrors() throws Exception {
        mvc.perform(post("/taxpayers/save").with(csrf())
                        .param("fullName", "Иванов Иван")
                        .param("inn", "123")
                        .param("children", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("taxpayer-form"))
                .andExpect(model().attributeHasFieldErrors("taxpayer", "inn"));
        verify(service, never()).save(any());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void save_blankName_andNegativeChildren_returnErrors() throws Exception {
        mvc.perform(post("/taxpayers/save").with(csrf())
                        .param("fullName", "")
                        .param("inn", "1234567890")
                        .param("children", "-1"))
                .andExpect(model().attributeHasFieldErrors("taxpayer", "fullName", "children"));
        verify(service, never()).save(any());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void save_duplicateInn_returnsError() throws Exception {
        when(service.isInnTaken(anyString(), anyInt())).thenReturn(true);
        mvc.perform(post("/taxpayers/save").with(csrf())
                        .param("fullName", "Иванов Иван")
                        .param("inn", "1234567890")
                        .param("children", "0"))
                .andExpect(view().name("taxpayer-form"))
                .andExpect(model().attributeHasFieldErrorCode("taxpayer", "inn", "duplicate"));
        verify(service, never()).save(any());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void delete_redirectsAndDeletes() throws Exception {
        mvc.perform(post("/taxpayers/delete/5").with(csrf()))
                .andExpect(redirectedUrl("/taxpayers"));
        verify(service).delete(5);
    }

    @Test
    @WithMockUser(roles = "USER")
    void delete_forUser_forbidden() throws Exception {
        mvc.perform(post("/taxpayers/delete/5").with(csrf())).andExpect(status().isForbidden());
        verify(service, never()).delete(anyInt());
    }
}
