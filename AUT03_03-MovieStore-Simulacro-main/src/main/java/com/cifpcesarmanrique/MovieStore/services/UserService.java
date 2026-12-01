package com.cifpcesarmanrique.MovieStore.services;

import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.Role;
import com.cifpcesarmanrique.MovieStore.models.User;
import com.cifpcesarmanrique.MovieStore.repositories.UserRepository;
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
    public boolean existsByMovieFan(String movieFan) {
        return ur.existsUserByMovieFan(movieFan);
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
        User user = ur.findByEmail(username);

        if(user == null){
            throw new UsernameNotFoundException("Usuario "+username+" no encontrado");
        }

        List<Role> roles = user.getRoles();
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        roles.forEach(role -> {
            authorities.add(new SimpleGrantedAuthority(role.getName()));
        });

        return new org.springframework.security.core.userdetails.User(
                user.getMovieFan(),
                user.getPassword(),
                true,
                true,
                true,
                true,
                authorities
        );
    }


}
