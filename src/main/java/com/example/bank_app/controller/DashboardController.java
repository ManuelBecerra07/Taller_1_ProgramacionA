package com.example.bank_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class DashboardController {

    // Página de login
    @GetMapping("/login")
    public String login(Principal principal) {
        // Si el usuario ya está autenticado, lo mandamos al dashboard
        if (principal != null) {
            return "redirect:/dashboard";
        }
        return "login"; // tu login.html
    }

    // Página del dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        model.addAttribute("username", principal.getName());
        return "dashboard"; // tu dashboard.html
    }
}





