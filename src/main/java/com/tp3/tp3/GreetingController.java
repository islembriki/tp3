package com.tp3.tp3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

@Controller
public class GreetingController {

    @GetMapping("/formulaire")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "form"; // Va chercher form.html ou form.jsp
    }

    @PostMapping("/bonjour")
    public String submitForm(@Valid @ModelAttribute("user") User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "form"; // Reste sur la page en cas d'erreur (Exemple 5)
        }
        return "result"; // Affiche le résultat si tout est OK
    }
}