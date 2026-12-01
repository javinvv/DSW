package com.cifpcesarmanrique.MovieStore.interfaces;

import com.cifpcesarmanrique.MovieStore.models.User;

public interface IUserService {
    boolean existsByMovieFan(String user);
    void createUser(User user);

    boolean existsByEmail(String email);
}
