package com.cifpcesarmanrique.MovieStore.interfaces;

import com.cifpcesarmanrique.MovieStore.models.User;

public interface IUserService {
    boolean existsByMovieFan(String movieFan);

    boolean existsByEmail(String email);

    User findByMovieFan(String movieFan);

    void createUser(User user);
}
