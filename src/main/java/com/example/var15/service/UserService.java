package com.example.var15.service;

import com.example.var15.dao.RoleDao;
import com.example.var15.dao.UserDao;
import com.example.var15.domain.AppUser;
import com.example.var15.domain.RegistrationForm;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    public static final String ROLE_USER = "ROLE_USER";

    private final UserDao userDao;
    private final RoleDao roleDao;
    private final PasswordEncoder encoder;

    public UserService(UserDao userDao, RoleDao roleDao, PasswordEncoder encoder) {
        this.userDao = userDao;
        this.roleDao = roleDao;
        this.encoder = encoder;
    }

    public AppUser findByUsername(String username) { return userDao.findByUsername(username); }
    public boolean usernameTaken(String username) { return userDao.existsByUsername(username.trim()); }
    public boolean emailTaken(String email) { return userDao.existsByEmail(email.trim()); }

    /** Регистрация обычного пользователя: пароль хешируется BCrypt, роль ROLE_USER. */
    @Transactional
    public void register(RegistrationForm f) {
        createUser(f.getUsername().trim(), f.getEmail().trim().toLowerCase(), f.getPassword(), ROLE_USER);
    }

    @Transactional
    public void createUser(String username, String email, String rawPassword, String roleName) {
        Integer roleId = roleDao.findIdByName(roleName);
        if (roleId == null) throw new IllegalStateException("Роль не найдена: " + roleName);
        userDao.insert(username, email, encoder.encode(rawPassword), roleId);
    }
}
