package com.example.var15.controller;

import com.example.var15.config.SecurityConfig;
import com.example.var15.domain.RegistrationForm;
import com.example.var15.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@Import(SecurityConfig.class)
class AuthControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean UserService userService;

    private MockHttpServletRequestBuilder registerPost(String user, String email, String pass, String confirm) {
        return post("/register").with(csrf())
                .param("username", user).param("email", email)
                .param("password", pass).param("confirmPassword", confirm);
    }

    @Test
    void loginPage_isPublic() throws Exception {
        mvc.perform(get("/login")).andExpect(status().isOk()).andExpect(view().name("login"));
    }

    @Test
    void registerPage_isPublic() throws Exception {
        mvc.perform(get("/register"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("registrationForm"));
    }

    @Test
    void register_valid_redirectsToLogin() throws Exception {
        mvc.perform(registerPost("john_1", "john@example.com", "secret1", "secret1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?registered"));
        verify(userService).register(any(RegistrationForm.class));
    }

    @Test
    void register_passwordMismatch_returnsError() throws Exception {
        mvc.perform(registerPost("john_1", "john@example.com", "secret1", "other11"))
                .andExpect(status().isOk())
                .andExpect(view().name("register"))
                .andExpect(model().attributeHasFieldErrors("registrationForm", "confirmPassword"));
        verify(userService, never()).register(any());
    }

    @Test
    void register_invalidFields_returnErrors() throws Exception {
        mvc.perform(registerPost("a!", "not-an-email", "123", "123"))
                .andExpect(view().name("register"))
                .andExpect(model().attributeHasFieldErrors("registrationForm", "username", "email", "password"));
        verify(userService, never()).register(any());
    }

    @Test
    void register_duplicateUsername_returnsError() throws Exception {
        when(userService.usernameTaken("john_1")).thenReturn(true);
        mvc.perform(registerPost("john_1", "john@example.com", "secret1", "secret1"))
                .andExpect(model().attributeHasFieldErrorCode("registrationForm", "username", "duplicate"));
        verify(userService, never()).register(any());
    }

    @Test
    void register_duplicateEmail_returnsError() throws Exception {
        when(userService.emailTaken("john@example.com")).thenReturn(true);
        mvc.perform(registerPost("john_1", "john@example.com", "secret1", "secret1"))
                .andExpect(model().attributeHasFieldErrorCode("registrationForm", "email", "duplicate"));
    }

    @Test
    void forbiddenPage_returns403Status() throws Exception {
        mvc.perform(get("/403")).andExpect(status().isForbidden()).andExpect(view().name("403"));
    }
}
