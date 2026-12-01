package com.cifpcesarmanrique.MovieStore.seeders;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.Role;
import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class UserRoleSeeder implements CommandLineRunner {
    @Autowired
    private IRoleService rs;

    @Autowired
    private IUserService us;

    @Override
    public void run(String... args) throws Exception {
        //Creo Roles
        if (!rs.existsRole("ROLE_USER")) rs.createRole(new Role("ROLE_USER"));
        if (!rs.existsRole("ROLE_COMERCIAL")) rs.createRole(new Role("ROLE_COMERCIAL"));

        try{
            //Usuarios Rol USER
            Role userRole = rs.getRole("ROLE_USER");

            if(!us.existsByMovieFan("user")){
                //Creo usuario/os
                User user = new User(
                        "user",
                        new BCryptPasswordEncoder().encode("movieStore"),
                        "user@moviestore.com",
                        Arrays.asList(userRole));
                us.createUser(user);
            }

            //Usuarios Rol COMERCIAL
            Role comercialRole = rs.getRole("ROLE_COMERCIAL");

            if(!us.existsByMovieFan("comercial1")){
                //Creo usuario/os
                User comercial1 = new User(
                        "comercial1",
                        new BCryptPasswordEncoder().encode("movieStore"),
                        "comercial1@moviestore.com",
                        Arrays.asList(comercialRole));
                us.createUser(comercial1);
            }

            if(!us.existsByMovieFan("comercial2")){
                //Creo usuario/os
                User comercial2 = new User(
                        "comercial2",
                        new BCryptPasswordEncoder().encode("movieStore"),
                        "comercial2@moviestore.com",
                        Arrays.asList(comercialRole));
                us.createUser(comercial2);
            }

        }catch(Exception e){
            System.out.println("Ese usuario ya estaba creado");
        }
    }
}
