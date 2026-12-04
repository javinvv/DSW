package com.cifpcesarmanrique.MovieStore.seeders;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@Order(2)
public class UserSeeder implements CommandLineRunner {
    @Autowired
    private IRoleService rs;

    @Autowired
    private IUserService us;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUser("user", "supervisor1@moviestore.com", "ROLE_USER");
        createUser("comercial1", "comercial1@moviestore.com", "ROLE_COMERCIAL");
        createUser("comercial2", "comercial2@moviestore.com", "ROLE_COMERCIAL");
    }

    // Crea el usuario con la contraseña encriptada si todavía no existe
    private void createUser(String movieFan, String email, String roleName) {
        if (us.existsByMovieFan(movieFan)) return;

        User user = new User(movieFan, passwordEncoder.encode("movieStore"), email, new ArrayList<>());
        user.getRoles().add(rs.getRole(roleName));
        us.createUser(user);
    }
}
