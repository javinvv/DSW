package com.cifpcesarmanrique.Personajes.controllers;

import com.cifpcesarmanrique.Personajes.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsersController {
    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    /** Listado de usuarios (solo ADMIN, ver SecurityConfig). */
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users";
    }
}
