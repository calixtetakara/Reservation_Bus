package com.example.paiement_service.dto;

public class ReservationResponse {

    private String id;
    private String utilisateurId;
    private String trajetId;
    private int numeroSiege;
    private String statut;
    private String cleIdempotence;

    public ReservationResponse() {}

    // Getters et setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(String utilisateurId) { this.utilisateurId = utilisateurId; }

    public String getTrajetId() { return trajetId; }
    public void setTrajetId(String trajetId) { this.trajetId = trajetId; }

    public int getNumeroSiege() { return numeroSiege; }
    public void setNumeroSiege(int numeroSiege) { this.numeroSiege = numeroSiege; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getCleIdempotence() { return cleIdempotence; }
    public void setCleIdempotence(String cleIdempotence) { this.cleIdempotence = cleIdempotence; }
}