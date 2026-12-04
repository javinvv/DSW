package com.cifpcesarmanrique.MovieStore.controllers;

import com.cifpcesarmanrique.MovieStore.exceptions.MovieNotFoundException;
import com.cifpcesarmanrique.MovieStore.interfaces.IMovieService;
import com.cifpcesarmanrique.MovieStore.interfaces.ISaleService;
import com.cifpcesarmanrique.MovieStore.models.Movie;
import com.cifpcesarmanrique.MovieStore.models.Sale;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class SaleController {

    @Autowired
    private IMovieService ms;

    @Autowired
    private ISaleService ss;

    // Del formulario solo se acepta "units". La película y el comercial los pone el servidor
    @InitBinder("sale")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id", "movie", "comercial");
    }

    // Muestra el formulario de nueva venta de una película
    @PreAuthorize("hasRole('COMERCIAL')")
    @GetMapping("/sales/create")
    public String create(@RequestParam(name = "movie", required = false, defaultValue = "0") int movieId, Model model) {
        try {
            model.addAttribute("movie", ms.getMovie(movieId));
        } catch (MovieNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }

        model.addAttribute("sale", new Sale());
        return "sales/create";
    }

    // Procesa el formulario: valida las unidades y guarda la venta
    @PreAuthorize("hasRole('COMERCIAL')")
    @PostMapping("/sales/create")
    public String store(
            @RequestParam(name = "movie", required = false, defaultValue = "0") int movieId,
            @Valid @ModelAttribute("sale") Sale sale,
            BindingResult bindingResult,
            Principal principal,
            Model model) {

        Movie movie;
        try {
            movie = ms.getMovie(movieId);
        } catch (MovieNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }

        // Si hay errores se vuelve al formulario sin guardar nada
        if (bindingResult.hasErrors()) {
            model.addAttribute("movie", movie);
            return "sales/create";
        }

        sale.setMovie(movie);
        sale.setComercial(principal.getName()); // movieFan del usuario autenticado
        ss.create(sale);

        return "redirect:/movies/" + movieId;
    }
}
