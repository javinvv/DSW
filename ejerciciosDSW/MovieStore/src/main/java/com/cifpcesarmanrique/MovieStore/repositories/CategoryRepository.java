package com.cifpcesarmanrique.MovieStore.repositories;

import com.cifpcesarmanrique.MovieStore.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
