package com.cifpcesarmanrique.MovieStore.security;

import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.Role;
import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private IUserService us;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = us.findByMovieFan(username);

        if (user == null) {
            throw new UsernameNotFoundException("Usuario " + username + " no encontrado");
        }

        // Convierto los roles del usuario en permisos de Spring Security
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        for (Role role : user.getRoles()) {
            authorities.add(new SimpleGrantedAuthority(role.getName()));
        }

        return new org.springframework.security.core.userdetails.User(
                user.getMovieFan(),
                user.getPassword(),
                authorities
        );
    }
}
