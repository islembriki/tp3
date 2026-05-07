package com.tp3.tp3;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class User {
    @NotBlank(message = "Le nom ne peut pas être vide")
    private String nom;

    @Size(min = 2, message = "Le prénom doit avoir au moins 2 caractères")
    private String prenom;

    // Getters et Setters (Indispensables !)
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
}