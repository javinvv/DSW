package com.cifpcesarmanrique.Personajes.repositories;

import com.cifpcesarmanrique.Personajes.models.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, Integer> {
    @Query("""
        SELECT c FROM Character c
        WHERE (:q IS NULL OR :q = ''
          OR LOWER(c.name) LIKE LOWER(CONCAT('%', :q, '%'))
          OR LOWER(COALESCE(c.alias, '')) LIKE LOWER(CONCAT('%', :q, '%'))
          OR LOWER(COALESCE(c.universe, '')) LIKE LOWER(CONCAT('%', :q, '%'))
          OR LOWER(COALESCE(c.description, '')) LIKE LOWER(CONCAT('%', :q, '%')))
        AND (:categoryId IS NULL OR c.category.id = :categoryId)
        ORDER BY c.name ASC
        """)
    List<Character> searchAndFilter(@Param("q") String q, @Param("categoryId") Integer categoryId);

    List<Character> findAllByOrderByNameAsc();
    List<Character> findAllByOrderByNameDesc();
}
