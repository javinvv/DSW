package com.cifpcesarmanrique.MovieStore.repositories;

import com.cifpcesarmanrique.MovieStore.models.Category;
import com.cifpcesarmanrique.MovieStore.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
