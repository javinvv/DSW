package org.cifpcm.HyruleCatalog.services;

import org.cifpcm.HyruleCatalog.interfaces.ICategoryService;
import org.cifpcm.HyruleCatalog.models.Category;
import org.cifpcm.HyruleCatalog.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements ICategoryService {
    @Autowired
    private CategoryRepository cr;
    @Override
    public List<Category> getCategories() {
        return cr.findAll();
    }
}
