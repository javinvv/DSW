package com.cifpcesarmanrique.Personajes.controllers;

import com.cifpcesarmanrique.Personajes.dto.CharacterForm;
import com.cifpcesarmanrique.Personajes.models.Character;
import com.cifpcesarmanrique.Personajes.services.CategoryService;
import com.cifpcesarmanrique.Personajes.services.CharacterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/personajes")
public class CharacterController {
    private final CharacterService characterService;
    private final CategoryService categoryService;

    public CharacterController(CharacterService characterService, CategoryService categoryService) {
        this.characterService = characterService;
        this.categoryService = categoryService;
    }

    // ---------- Ver (cualquier usuario autenticado) ----------

    @GetMapping
    public String index(@RequestParam(required = false) String q,
                        @RequestParam(required = false) Integer categoryId,
                        @RequestParam(defaultValue = "name") String sort,
                        Authentication auth,
                        Model model) {
        List<Character> characters = characterService.search(q, categoryId, sort);
        model.addAttribute("characters", characters);
        // Ids de los personajes que el usuario actual puede editar/borrar (ADMIN: todos | MEDIUM: los suyos)
        Set<Integer> editableIds = characters.stream()
                .filter(c -> characterService.canModify(c, auth))
                .map(Character::getId)
                .collect(Collectors.toSet());
        model.addAttribute("editableIds", editableIds);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("selectedCategory", categoryId);
        model.addAttribute("sort", sort);
        return "characters/index";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable int id, Authentication auth, Model model) {
        Character character = getOr404(id);
        model.addAttribute("character", character);
        model.addAttribute("canModify", characterService.canModify(character, auth));
        return "characters/details";
    }

    // ---------- Crear (MEDIUM y ADMIN) ----------

    @GetMapping("/nuevo")
    public String createForm(Model model) {
        prepareForm(model, new CharacterForm(), null);
        return "characters/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("characterForm") CharacterForm form,
                         BindingResult result,
                         Authentication auth,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            prepareForm(model, null, null);
            return "characters/form";
        }
        characterService.create(form, auth.getName());
        redirectAttributes.addFlashAttribute("success", "Personaje creado correctamente.");
        return "redirect:/personajes";
    }

    // ---------- Editar (ADMIN: todos | MEDIUM: solo los suyos) ----------

    @GetMapping("/{id}/editar")
    public String editForm(@PathVariable int id, Authentication auth, Model model) {
        Character character = getOr404(id);
        checkCanModify(character, auth);
        prepareForm(model, CharacterForm.from(character), id);
        return "characters/form";
    }

    @PostMapping("/{id}/editar")
    public String update(@PathVariable int id,
                         @Valid @ModelAttribute("characterForm") CharacterForm form,
                         BindingResult result,
                         Authentication auth,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        Character character = getOr404(id);
        checkCanModify(character, auth);
        if (result.hasErrors()) {
            prepareForm(model, null, id);
            return "characters/form";
        }
        characterService.update(character, form);
        redirectAttributes.addFlashAttribute("success", "Personaje actualizado correctamente.");
        return "redirect:/personajes/" + id;
    }

    // ---------- Eliminar (ADMIN: todos | MEDIUM: solo los suyos) ----------

    @PostMapping("/{id}/eliminar")
    public String delete(@PathVariable int id, Authentication auth, RedirectAttributes redirectAttributes) {
        Character character = getOr404(id);
        checkCanModify(character, auth);
        characterService.delete(character);
        redirectAttributes.addFlashAttribute("success", "Personaje eliminado correctamente.");
        return "redirect:/personajes";
    }

    // ---------- Auxiliares ----------

    private Character getOr404(int id) {
        return characterService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Personaje no encontrado"));
    }

    private void checkCanModify(Character character, Authentication auth) {
        if (!characterService.canModify(character, auth)) {
            throw new AccessDeniedException("No tienes permiso para modificar este personaje");
        }
    }

    private void prepareForm(Model model, CharacterForm form, Integer characterId) {
        if (form != null) model.addAttribute("characterForm", form);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("characterId", characterId);
    }
}
