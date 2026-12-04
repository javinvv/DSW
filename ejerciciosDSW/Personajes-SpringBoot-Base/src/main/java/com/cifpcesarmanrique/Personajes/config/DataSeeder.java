package com.cifpcesarmanrique.Personajes.config;

import com.cifpcesarmanrique.Personajes.models.Category;
import com.cifpcesarmanrique.Personajes.models.Character;
import com.cifpcesarmanrique.Personajes.models.Role;
import com.cifpcesarmanrique.Personajes.models.User;
import com.cifpcesarmanrique.Personajes.repositories.CategoryRepository;
import com.cifpcesarmanrique.Personajes.repositories.CharacterRepository;
import com.cifpcesarmanrique.Personajes.repositories.UserRepository;
import com.cifpcesarmanrique.Personajes.services.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeder: al arrancar rellena la BD SOLO si está vacía (no duplica datos).
 *
 * Usuarios de prueba:
 *   admin  / admin123   -> ADMIN
 *   medium / medium123  -> MEDIUM
 *   basic  / basic123   -> BASIC
 */
@Component
public class DataSeeder implements CommandLineRunner {
    private final UserService userService;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CharacterRepository characterRepository;

    public DataSeeder(UserService userService, UserRepository userRepository,
                      CategoryRepository categoryRepository, CharacterRepository characterRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.characterRepository = characterRepository;
    }

    @Override
    public void run(String... args) {
        seedUsers();
        seedCategoriesAndCharacters();
    }

    private void seedUsers() {
        createUserIfMissing("admin", "admin@personajes.com", "España", "admin123", Role.ADMIN);
        createUserIfMissing("medium", "medium@personajes.com", "España", "medium123", Role.MEDIUM);
        createUserIfMissing("basic", "basic@personajes.com", "Francia", "basic123", Role.BASIC);
    }

    private void createUserIfMissing(String username, String email, String country, String password, Role role) {
        if (!userRepository.existsByUsername(username)) {
            userService.create(username, email, country, password, role);
        }
    }

    private void seedCategoriesAndCharacters() {
        if (categoryRepository.count() > 0 || characterRepository.count() > 0) return;

        Category heroe = categoryRepository.save(category("Héroe", "Personajes que suelen proteger a otros"));
        Category villano = categoryRepository.save(category("Villano", "Personajes antagonistas"));
        Category secundario = categoryRepository.save(category("Secundario", "Personajes de apoyo"));

        User admin = userRepository.findByUsername("admin").orElse(null);
        User medium = userRepository.findByUsername("medium").orElse(null);

        // DC -> creados por admin | Marvel -> creados por medium (para probar "solo los míos")
        characterRepository.save(character("Bruce Wayne", "Batman", "DC", "Empresario de Gotham que combate el crimen.", "Detective, estrategia y tecnología", heroe, admin));
        characterRepository.save(character("Clark Kent", "Superman", "DC", "Héroe de Krypton criado en la Tierra.", "Superfuerza, vuelo y visión calorífica", heroe, admin));
        characterRepository.save(character("Diana Prince", "Wonder Woman", "DC", "Princesa amazona y defensora de la humanidad.", "Fuerza, velocidad y habilidades de combate", heroe, admin));
        characterRepository.save(character("Joker", "El Joker", "DC", "Criminal conocido por su imprevisibilidad.", "Ingenio y manipulación", villano, admin));
        characterRepository.save(character("Peter Parker", "Spider-Man", "Marvel", "Joven héroe con habilidades arácnidas.", "Agilidad, sentido arácnido y telarañas", heroe, medium));
        characterRepository.save(character("Tony Stark", "Iron Man", "Marvel", "Inventor que utiliza una armadura avanzada.", "Tecnología e inteligencia", heroe, medium));
        characterRepository.save(character("Thanos", "Titán Loco", "Marvel", "Titán obsesionado con equilibrar el universo.", "Fuerza y poder cósmico", villano, medium));
        characterRepository.save(character("Loki", "Dios del Engaño", "Marvel", "Asgardiano experto en engaños y magia.", "Ilusionismo y magia", villano, medium));
        characterRepository.save(character("Samwise Gamgee", "Sam", "Tierra Media", "Compañero leal durante una misión peligrosa.", "Lealtad y resistencia", secundario, admin));
    }

    private Category category(String name, String description) {
        Category c = new Category();
        c.setName(name);
        c.setDescription(description);
        return c;
    }

    private Character character(String name, String alias, String universe, String description,
                                String power, Category category, User owner) {
        Character c = new Character();
        c.setName(name);
        c.setAlias(alias);
        c.setUniverse(universe);
        c.setDescription(description);
        c.setPower(power);
        c.setCategory(category);
        c.setOwner(owner);
        return c;
    }
}
