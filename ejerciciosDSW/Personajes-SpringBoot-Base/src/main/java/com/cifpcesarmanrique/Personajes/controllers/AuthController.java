package com.cifpcesarmanrique.Personajes.controllers;

import com.cifpcesarmanrique.Personajes.dto.RegisterForm;
import com.cifpcesarmanrique.Personajes.services.UserService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    private boolean isLoggedIn(Authentication auth) {
        return auth != null && !(auth instanceof AnonymousAuthenticationToken) && auth.isAuthenticated();
    }

    @GetMapping("/login")
    public String login(Authentication auth) {
        return isLoggedIn(auth) ? "redirect:/personajes" : "auth/login";
    }

    @GetMapping("/registration")
    public String registrationForm(Authentication auth, Model model) {
        if (isLoggedIn(auth)) return "redirect:/personajes";
        model.addAttribute("registerForm", new RegisterForm());
        return "auth/registration";
    }

    @PostMapping("/registration")
    public String register(@Valid @ModelAttribute("registerForm") RegisterForm form,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (!result.hasFieldErrors("username") && userService.usernameExists(form.getUsername().trim())) {
            result.rejectValue("username", "duplicate", "Este usuario ya está registrado !!!");
        }
        if (!result.hasFieldErrors("email") && userService.emailExists(form.getEmail().trim())) {
            result.rejectValue("email", "duplicate", "Este email ya está registrado!!!");
        }
        if (result.hasErrors()) {
            return "auth/registration";
        }
        userService.register(form);
        redirectAttributes.addFlashAttribute("registered", true);
        return "redirect:/login";
    }
}
