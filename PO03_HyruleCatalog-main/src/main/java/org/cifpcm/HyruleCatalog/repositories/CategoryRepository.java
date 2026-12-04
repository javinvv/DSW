package org.cifpcm.HyruleCatalog.repositories;

import org.cifpcm.HyruleCatalog.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
