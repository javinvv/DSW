package com.cifpcesarmanrique.MovieStore.services;

import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.User;
import com.cifpcesarmanrique.MovieStore.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {
    @Autowired
    private UserRepository ur;

    @Override
    public boolean existsByMovieFan(String movieFan) {
        return ur.existsUserByMovieFan(movieFan);
    }

    @Override
    public boolean existsByEmail(String email) {
        return ur.existsUserByEmail(email);
    }

    @Override
    public User findByMovieFan(String movieFan) {
        return ur.findByMovieFan(movieFan);
    }

    @Override
    public void createUser(User user) {
        ur.save(user);
    }
}
