package com.cifpcesarmanrique.Personajes.services;

import com.cifpcesarmanrique.Personajes.dto.CharacterForm;
import com.cifpcesarmanrique.Personajes.models.Character;
import com.cifpcesarmanrique.Personajes.repositories.CategoryRepository;
import com.cifpcesarmanrique.Personajes.repositories.CharacterRepository;
import com.cifpcesarmanrique.Personajes.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CharacterService {
    private final CharacterRepository repository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CharacterService(CharacterRepository repository,
                            CategoryRepository categoryRepository,
                            UserRepository userRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public List<Character> search(String q, Integer categoryId, String sort) {
        if ((q == null || q.isBlank()) && categoryId == null) {
            if ("nameDesc".equals(sort)) return repository.findAllByOrderByNameDesc();
            return repository.findAllByOrderByNameAsc();
        }
        return repository.searchAndFilter(q == null ? "" : q.trim(), categoryId);
    }

    public Optional<Character> findById(int id) {
        return repository.findById(id);
    }

    public Character create(CharacterForm form, String ownerUsername) {
        Character character = new Character();
        apply(character, form);
        character.setOwner(userRepository.findByUsername(ownerUsername).orElse(null));
        return repository.save(character);
    }

    public Character update(Character character, CharacterForm form) {
        apply(character, form);
        return repository.save(character);
    }

    public void delete(Character character) {
        repository.delete(character);
    }

    private void apply(Character c, CharacterForm f) {
        c.setName(f.getName().trim());
        c.setAlias(f.getAlias());
        c.setUniverse(f.getUniverse());
        c.setDescription(f.getDescription());
        c.setPower(f.getPower());
        c.setCategory(f.getCategoryId() == null ? null
                : categoryRepository.findById(f.getCategoryId()).orElse(null));
    }

    /**
     * Regla de permisos para editar/eliminar:
     *  - ADMIN  -> cualquier personaje
     *  - MEDIUM -> solo los que ha creado él
     *  - BASIC / anónimo -> ninguno
     * Se usa tanto en los controladores como en las plantillas (@characterService.canModify(...)).
     */
    public boolean canModify(Character character, Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) return false;
        if (hasRole(auth, "ROLE_ADMIN")) return true;
        return hasRole(auth, "ROLE_MEDIUM")
                && character.getOwner() != null
                && character.getOwner().getUsername().equals(auth.getName());
    }

    private boolean hasRole(Authentication auth, String role) {
        for (GrantedAuthority a : auth.getAuthorities()) {
            if (a.getAuthority().equals(role)) return true;
        }
        return false;
    }
}
