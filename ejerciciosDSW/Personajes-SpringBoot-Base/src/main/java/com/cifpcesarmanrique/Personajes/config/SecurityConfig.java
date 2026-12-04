package com.cifpcesarmanrique.Personajes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Públicas: inicio vacío, login/registro y páginas de error
                .requestMatchers("/", "/login", "/registration", "/error", "/error/**").permitAll()
                // Crear / editar / eliminar: MEDIUM y ADMIN
                // (que un MEDIUM solo toque SUS personajes se comprueba en CharacterController)
                .requestMatchers("/personajes/nuevo", "/personajes/*/editar", "/personajes/*/eliminar")
                    .hasAnyRole("MEDIUM", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/personajes").hasAnyRole("MEDIUM", "ADMIN")
                // Lista de usuarios: solo ADMIN
                .requestMatchers("/users").hasRole("ADMIN")
                // Solo un BASIC puede pasar a MEDIUM
                .requestMatchers("/premium/upgrade").hasRole("BASIC")
                // Ver personajes, premium, etc.: cualquier usuario autenticado
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/personajes", true)
                .failureUrl("/login?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );
        return http.build();
    }
}
