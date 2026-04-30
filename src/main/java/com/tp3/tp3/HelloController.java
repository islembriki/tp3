package com.tp3.tp3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalTime;

@Controller
public class HelloController {

    @GetMapping("/")
    public String afficherPage(Model model) {
        // Données dynamiques
        model.addAttribute("heure", LocalTime.now().toString());
        model.addAttribute("clef", "Hello from A2");
        return "index"; // Envoie vers index.jsp
    }

    @GetMapping("/test-erreur")
    @ResponseBody
    public String testErreur() {
        // On simule une erreur 400 (Bad Request) avec le nouveau format Spring 6
        throw new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.BAD_REQUEST, "Ceci est un message d'erreur standardisé Spring 6");
    }

    @Autowired
    private ProduitRepository repo;

    @GetMapping("/init-db")
    @ResponseBody
    public String init() {
        Produit p1 = new Produit(); p1.setNom("Ordinateur"); p1.setPrix(1200.0);
        Produit p2 = new Produit(); p2.setNom("Smartphone"); p2.setPrix(800.0);
        repo.save(p1);
        repo.save(p2);
        return "Base de données H2 initialisée ! <a href='liste-produits'>Voir la liste</a>";
    }

    @GetMapping("/liste-produits")
    public String liste(Model model) {
        model.addAttribute("lesProduits", repo.findAll());
        return "produits"; // cherchera produits.html
    }
}