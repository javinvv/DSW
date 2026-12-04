package org.cifpcm.HyruleCatalog.seeders;

import org.cifpcm.HyruleCatalog.interfaces.IRoleService;
import org.cifpcm.HyruleCatalog.interfaces.IUserService;
import org.cifpcm.HyruleCatalog.models.Role;
import org.cifpcm.HyruleCatalog.models.User;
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
        if (!rs.existsRole("ROLE_EXPERT")) rs.createRole(new Role("ROLE_EXPERT"));
        if (!rs.existsRole("ROLE_ADMIN")) rs.createRole(new Role("ROLE_ADMIN"));

        try{
            //Usuarios Rol EXPERT
            Role role = rs.getRole("ROLE_EXPERT");

            if(!us.existsByUserName("expert")){
                //Creo usuario/os
                User user = new User(
                        "expert",
                        new BCryptPasswordEncoder().encode("expert"),
                        "expert@hyrule.com",
                        Arrays.asList(role));
                us.createUser(user);
            }

            //Usuarios Rol ADMIN

            if(!us.existsByUserName("admin")){
                //Creo usuario/os
                User admin = new User(
                        "admin",
                        new BCryptPasswordEncoder().encode("admin"),
                        "admin@hyrule.com",
                        Arrays.asList(role));
                us.createUser(admin);
            }

        }catch(Exception e){
            System.out.println("Ese usuario ya estaba creado");
        }
    }
}
