package com.cifpcesarmanrique.MovieStore.seeders;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.models.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1) // Los roles se crean antes que los usuarios
public class RoleSeeder implements CommandLineRunner {
    @Autowired
    private IRoleService rs;

    @Override
    public void run(String... args) {
        // Creo los roles solo si no existen
        if (!rs.existsRole("ROLE_USER")) rs.createRole(new Role("ROLE_USER"));
        if (!rs.existsRole("ROLE_COMERCIAL")) rs.createRole(new Role("ROLE_COMERCIAL"));
    }
}
