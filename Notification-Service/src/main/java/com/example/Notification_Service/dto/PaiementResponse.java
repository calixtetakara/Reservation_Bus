package com.example.Notification_Service.dto;

public class PaiementResponse {

    private String id;
    private String reservationId;
    private int montant;
    private String methode;
    private String statut;

    public PaiementResponse(){}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getReservationId() { return reservationId; }
    public void setReservationId(String reservationId) { this.reservationId = reservationId; }

    public int getMontant() { return montant; }
    public void setMontant(int montant) { this.montant = montant; }

    public String getMethode() { return methode; }
    public void setMethode(String methode) { this.methode = methode; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}