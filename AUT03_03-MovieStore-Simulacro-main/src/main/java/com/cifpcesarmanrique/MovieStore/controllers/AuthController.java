package com.cifpcesarmanrique.MovieStore.controllers;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private IUserService us;

    @Autowired
    private IRoleService rs;

    @GetMapping("/login")
    public String login(){
        return "auth/login";
    }

    @GetMapping("/registration")
    public String registrationForm(Model model) {
        //UserDto user = new UserDto();
        model.addAttribute("user", new User());
        return "auth/register";
    }

    @PostMapping("/registration")
    public String registration(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            Model model) {

        if (us.existsByMovieFan(user.getMovieFan())){
            bindingResult.rejectValue("movieFan", null,"Este usuario ya está registrado !!!");
        }

        if (us.existsByEmail(user.getEmail())){
            bindingResult.rejectValue("email", null,"Este email ya está registrado!!!");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("user", user);
            return "auth/register";
        }

        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        user.getRoles().add(rs.getRole("ROLE_USER"));
        us.createUser(user);
        return "redirect:/login";
    }
}
