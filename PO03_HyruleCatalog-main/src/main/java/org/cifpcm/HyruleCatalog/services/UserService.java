package org.cifpcm.HyruleCatalog.services;

import org.cifpcm.HyruleCatalog.interfaces.IUserService;
import org.cifpcm.HyruleCatalog.models.Role;
import org.cifpcm.HyruleCatalog.models.User;
import org.cifpcm.HyruleCatalog.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService implements IUserService, UserDetailsService {
    @Autowired
    private UserRepository ur;

    @Override
    public boolean existsByUserName(String userName) {
        return ur.existsUserByUserName(userName);
    }

    @Override
    public void createUser(User user) {
        ur.save(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return ur.existsUserByEmail(email);
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = ur.findByUserName(username);

        if(user == null){
            throw new UsernameNotFoundException("Usuario "+username+" no encontrado");
        }

        List<Role> roles = user.getRoles();
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        roles.forEach(role -> {
            authorities.add(new SimpleGrantedAuthority(role.getName()));
        });

        return new org.springframework.security.core.userdetails.User(
                user.getUser(),
                user.getPassword(),
                true,
                true,
                true,
                true,
                authorities
        );
    }
}
