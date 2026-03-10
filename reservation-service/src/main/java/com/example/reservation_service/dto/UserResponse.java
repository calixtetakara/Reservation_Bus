package com.example.reservation_service.dto;

public class UserResponse {

    private String id;
    private String nomComplet;
    private String email;

    // Constructeur vide requis pour Jackson
    public UserResponse() {}

    // Constructeur complet (optionnel)
    public UserResponse(String id, String nomComplet, String email) {
        this.id = id;
        this.nomComplet = nomComplet;
        this.email = email;
    }

    // Getters et setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNomComplet() { return nomComplet; }
    public void setNomComplet(String nomComplet) { this.nomComplet = nomComplet; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
}
