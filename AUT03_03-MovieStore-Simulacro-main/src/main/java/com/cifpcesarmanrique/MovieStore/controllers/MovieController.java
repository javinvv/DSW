package com.cifpcesarmanrique.MovieStore.controllers;

import com.cifpcesarmanrique.MovieStore.exceptions.MovieNotFoundException;
import com.cifpcesarmanrique.MovieStore.interfaces.IMovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class MovieController {
    @Autowired
    private IMovieService ms;

    @GetMapping("/movies")
    public String index(Model model){
        model.addAttribute("movies", ms.findAll());
        return "movies/index";
    }

    @GetMapping("/movies/{id}")
    public String detail(@PathVariable int id, Model model){
        try {
            model.addAttribute("movie", ms.getMovie(id));
        } catch (MovieNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }
        return "movies/details";
    }


}
