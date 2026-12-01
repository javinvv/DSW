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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SaleController {

    @Autowired
    private IMovieService ms;

    @Autowired
    private ISaleService ss;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/sales/create")
    public String create(@RequestParam(name = "movie", required = false, defaultValue = "1") int movieId, Model model) {
        model.addAttribute("sale", new Sale());

        return "sales/create";
    }
}