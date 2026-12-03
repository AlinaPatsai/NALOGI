package com.example.var15.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // внутренние forward на JSP не должны проверяться повторно (Spring Security 6)
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
                // анонимам: главная, каталог, логин, регистрация, статика, страницы ошибок
                .requestMatchers("/", "/catalog", "/login", "/register", "/403", "/error",
                                 "/css/**", "/js/**", "/images/**").permitAll()
                // админ-панель и весь CRUD — только администратор
                .requestMatchers("/admin/**", "/taxpayers/**", "/income-types/**",
                                 "/incomes/**", "/deductions/**").hasRole("ADMIN")
                // бизнес-сценарий (расчёт налога) и личный кабинет — только пользователь
                .requestMatchers("/tax-calculation/**", "/cabinet/**").hasRole("USER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            // вошёл, но роли не хватает -> страница 403
            .exceptionHandling(ex -> ex.accessDeniedPage("/403"));
        return http.build();
    }
}
