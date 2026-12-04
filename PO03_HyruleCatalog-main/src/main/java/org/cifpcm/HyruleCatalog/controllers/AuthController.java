package org.cifpcm.HyruleCatalog.controllers;

import jakarta.validation.Valid;
import org.cifpcm.HyruleCatalog.interfaces.IRoleService;
import org.cifpcm.HyruleCatalog.interfaces.IUserService;
import org.cifpcm.HyruleCatalog.models.User;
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
    @GetMapping("/login")
    public String  login(){
        return "auth/login";
    }
    @GetMapping("/registration")
    public String registrationForm(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }
}
