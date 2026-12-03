package com.example.var15.service;

import com.example.var15.dao.RoleDao;
import com.example.var15.dao.UserDao;
import com.example.var15.domain.RegistrationForm;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock UserDao userDao;
    @Mock RoleDao roleDao;
    @Mock PasswordEncoder encoder;
    @InjectMocks UserService service;

    @Test
    void register_createsUserWithRoleUserAndHashedPassword() {
        RegistrationForm f = new RegistrationForm();
        f.setUsername("  john  ");
        f.setEmail(" John@Example.COM ");
        f.setPassword("secret1");
        when(roleDao.findIdByName(UserService.ROLE_USER)).thenReturn(2);
        when(encoder.encode("secret1")).thenReturn("HASH");

        service.register(f);

        verify(userDao).insert("john", "john@example.com", "HASH", 2);
    }

    @Test
    void createUser_unknownRole_throws() {
        when(roleDao.findIdByName("ROLE_X")).thenReturn(null);

        assertThrows(IllegalStateException.class,
                () -> service.createUser("a", "a@a.ru", "pass123", "ROLE_X"));
        verify(userDao, never()).insert(any(), any(), any(), anyInt());
    }

    @Test
    void usernameTaken_trimsAndDelegates() {
        when(userDao.existsByUsername("bob")).thenReturn(true);
        org.junit.jupiter.api.Assertions.assertTrue(service.usernameTaken("  bob "));
    }

    @Test
    void emailTaken_trimsAndDelegates() {
        when(userDao.existsByEmail("b@b.ru")).thenReturn(false);
        org.junit.jupiter.api.Assertions.assertFalse(service.emailTaken(" b@b.ru "));
    }
}
