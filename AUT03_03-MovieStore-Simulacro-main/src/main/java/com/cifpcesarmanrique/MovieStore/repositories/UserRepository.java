package com.cifpcesarmanrique.MovieStore.repositories;

import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String movieFan);
    boolean existsUserByMovieFan(String movieFan);
    boolean existsUserByEmail(String email);
}
