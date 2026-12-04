package com.cifpcesarmanrique.Personajes.services;

import com.cifpcesarmanrique.Personajes.models.Category;
import com.cifpcesarmanrique.Personajes.repositories.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> findAll() {
        return repository.findAllByOrderByNameAsc();
    }
}
