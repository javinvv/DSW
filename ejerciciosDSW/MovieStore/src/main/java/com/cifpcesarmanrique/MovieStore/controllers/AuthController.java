package com.cifpcesarmanrique.MovieStore.controllers;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private IUserService us;

    @Autowired
    private IRoleService rs;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Evita que el formulario pueda enviar un id o roles (por ejemplo ROLE_COMERCIAL)
    @InitBinder("user")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id", "roles");
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/registration")
    public String registrationForm(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }

    // Registra un usuario nuevo con el rol USER
    @PostMapping("/registration")
    public String registration(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult) {

        if (us.existsByMovieFan(user.getMovieFan())) {
            bindingResult.rejectValue("movieFan", "duplicado", "Este usuario ya está registrado !!!");
        }

        if (us.existsByEmail(user.getEmail())) {
            bindingResult.rejectValue("email", "duplicado", "Este email ya está registrado!!!");
        }

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.getRoles().add(rs.getRole("ROLE_USER"));
        us.createUser(user);
        return "redirect:/login";
    }
}
