package com.cifpcesarmanrique.Personajes.services;

import com.cifpcesarmanrique.Personajes.dto.RegisterForm;
import com.cifpcesarmanrique.Personajes.models.Role;
import com.cifpcesarmanrique.Personajes.models.User;
import com.cifpcesarmanrique.Personajes.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())   // genera ROLE_BASIC / ROLE_MEDIUM / ROLE_ADMIN
                .build();
    }

    public Optional<User> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    public boolean usernameExists(String username) {
        return repository.existsByUsername(username);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    /** Todo usuario que se registra empieza con el perfil BASIC. */
    public User register(RegisterForm form) {
        User user = new User();
        user.setUsername(form.getUsername().trim());
        user.setEmail(form.getEmail().trim());
        user.setCountry(form.getCountry().trim());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole(Role.BASIC);
        return repository.save(user);
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User create(String username, String email, String country, String rawPassword, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setCountry(country);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        return repository.save(user);
    }

    /** Premium: BASIC pasa a MEDIUM. */
    public User upgradeToMedium(String username) {
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        if (user.getRole() == Role.BASIC) {
            user.setRole(Role.MEDIUM);
            repository.save(user);
        }
        return user;
    }
}
