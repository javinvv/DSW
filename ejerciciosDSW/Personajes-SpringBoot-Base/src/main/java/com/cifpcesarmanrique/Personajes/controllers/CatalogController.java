package com.cifpcesarmanrique.Personajes.controllers;

import com.cifpcesarmanrique.Personajes.services.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogController {
    private final CharacterService characterService;

    public CatalogController(CharacterService characterService) {
        this.characterService = characterService;
    }

    /** Catálogo de solo lectura con todos los personajes (cualquier usuario con sesión). */
    @GetMapping("/catalogo")
    public String catalog(Model model) {
        model.addAttribute("characters", characterService.search(null, null, "name"));
        return "catalog";
    }
}
