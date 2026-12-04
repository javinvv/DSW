package com.cifpcesarmanrique.MovieStore.repositories;

import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByMovieFan(String movieFan);
    boolean existsUserByMovieFan(String movieFan);
    boolean existsUserByEmail(String email);
}
