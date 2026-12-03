package com.example.var15.config;

import com.example.var15.dao.RoleDao;
import com.example.var15.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// на старте создаёт роли и администратора по умолчанию admin / admin123если их ещё не
@Component
public class DataInitializer implements CommandLineRunner {
    private final RoleDao roleDao;
    private final UserService userService;

    public DataInitializer(RoleDao roleDao, UserService userService) {
        this.roleDao = roleDao;
        this.userService = userService;
    }

    @Override
    public void run(String... args) {
        for (String role : new String[]{UserService.ROLE_ADMIN, UserService.ROLE_USER}) {
            if (roleDao.findIdByName(role) == null) roleDao.insert(role);
        }
        if (userService.findByUsername("admin") == null) {
            userService.createUser("admin", "admin@example.com", "admin123", UserService.ROLE_ADMIN);
        }
    }
}
