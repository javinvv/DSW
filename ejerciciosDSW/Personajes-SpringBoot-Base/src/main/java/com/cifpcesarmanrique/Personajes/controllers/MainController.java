package com.cifpcesarmanrique.Personajes.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    /** Inicio vacío a propósito: los personajes están en su propia pestaña (/personajes). */
    @GetMapping("/")
    public String index() {
        return "home";
    }
}
