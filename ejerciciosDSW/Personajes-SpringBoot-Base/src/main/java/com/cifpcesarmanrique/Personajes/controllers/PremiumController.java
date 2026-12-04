package com.cifpcesarmanrique.Personajes.controllers;

import com.cifpcesarmanrique.Personajes.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PremiumController {
    private final UserService userService;
    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    public PremiumController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/premium")
    public String premium() {
        return "premium";
    }

    /** El usuario BASIC pasa a MEDIUM (simulado, sin pago real). */
    @PostMapping("/premium/upgrade")
    public String upgrade(Authentication auth,
                          HttpServletRequest request,
                          HttpServletResponse response,
                          RedirectAttributes redirectAttributes) {
        userService.upgradeToMedium(auth.getName());

        // Refrescar la sesión para que el nuevo rol (MEDIUM) se aplique sin volver a iniciar sesión
        UserDetails details = userService.loadUserByUsername(auth.getName());
        Authentication newAuth = UsernamePasswordAuthenticationToken.authenticated(
                details, null, details.getAuthorities());
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(newAuth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);

        redirectAttributes.addFlashAttribute("success",
                "¡Ya eres Medium! Ahora puedes crear personajes y gestionar los tuyos.");
        return "redirect:/personajes";
    }
}
