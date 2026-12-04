package org.cifpcm.HyruleCatalog.controllers;

import jakarta.validation.Valid;
import org.cifpcm.HyruleCatalog.exceptions.GameNotFoundException;
import org.cifpcm.HyruleCatalog.interfaces.ICategoryService;
import org.cifpcm.HyruleCatalog.interfaces.IGameService;
import org.cifpcm.HyruleCatalog.models.Game;
import org.cifpcm.HyruleCatalog.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GameController {
    @Autowired
    private IGameService gs;

    @Autowired
    private ICategoryService cs;

    @GetMapping("/games")
    public String listGames(Model model){
        model.addAttribute("games", gs.findAll());

        return "games/list";
    }

    @GetMapping("/games/{id}")
    public String gameDetail(@PathVariable int id, Model model){
        try {
            model.addAttribute("game", gs.getGame(id));
        } catch (GameNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }
        return "games/details";
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'EXPERT')")
    @GetMapping ("/games/edit/{id}")
    public String editGame(@PathVariable int id, Model model) {
        String response = "";
        try {
            model.addAttribute("game", gs.getGame(id));
            model.addAttribute("categories", cs.getCategories());
            response = "games/edit";
        } catch (GameNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            response = "error/error";
        }

        return response;
    }


    @PreAuthorize("hasAnyRole('ADMIN', 'EXPERT')")
    @PostMapping("/games/edit/{id}")
    public String editAlbum(@PathVariable int id, @Valid @ModelAttribute("game") Game game, BindingResult bindingResult, Model model) {
        String response = "";
        game.setId(id);
        if (bindingResult.hasErrors()) {
            response = "games/edit";
        } else {
            gs.editGame(game);
            response = "redirect:/games";
        }
        return response;
    }
    @GetMapping("/games/NuevasEdiciones/{id}")
    public String NuevasEdiciones(@PathVariable int id, Model model){
        try {
            model.addAttribute("game", gs.getGame(id));
        } catch (GameNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }
        return "games/NuevasEdiciones";
    }
}
