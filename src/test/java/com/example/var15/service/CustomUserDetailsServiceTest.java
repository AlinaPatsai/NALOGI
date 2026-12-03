package com.example.var15.service;

import com.example.var15.dao.UserDao;
import com.example.var15.domain.AppUser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomUserDetailsServiceTest {
    @Mock UserDao userDao;
    @InjectMocks CustomUserDetailsService service;

    @Test
    void loadUser_found_returnsDetailsWithRole() {
        AppUser u = new AppUser();
        u.setUsername("john");
        u.setPasswordHash("HASH");
        u.setRoleName("ROLE_USER");
        when(userDao.findByUsername("john")).thenReturn(u);

        UserDetails d = service.loadUserByUsername("john");

        assertEquals("john", d.getUsername());
        assertEquals("HASH", d.getPassword());
        assertTrue(d.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_USER")));
    }

    @Test
    void loadUser_notFound_throws() {
        when(userDao.findByUsername("nobody")).thenReturn(null);
        assertThrows(UsernameNotFoundException.class, () -> service.loadUserByUsername("nobody"));
    }
}
