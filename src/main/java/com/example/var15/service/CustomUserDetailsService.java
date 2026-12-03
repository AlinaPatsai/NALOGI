package com.example.var15.service;

import com.example.var15.dao.UserDao;
import com.example.var15.domain.AppUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// Загружает пользователя из таблицы app_user для Spring Security
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserDao userDao;
    public CustomUserDetailsService(UserDao userDao) { this.userDao = userDao; }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser u = userDao.findByUsername(username);
        if (u == null) throw new UsernameNotFoundException("Пользователь не найден: " + username);
        return User.withUsername(u.getUsername())
                .password(u.getPasswordHash())
                .authorities(u.getRoleName())   // ROLE_ADMIN / ROLE_USER
                .build();
    }
}
