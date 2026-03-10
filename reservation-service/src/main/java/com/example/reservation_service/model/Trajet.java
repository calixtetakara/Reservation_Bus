package com.example.reservation_service.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "trajets")
public class Trajet {

    @Id
    @GeneratedValue
    private UUID id;

    private String villesDepart;

    private String villeArrivee;

    private LocalDate dateDepart;

    private int nombreSiegesTotal;

    private double prix;

    public Trajet() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getVillesDepart() {
        return villesDepart;
    }

    public void setVillesDepart(String villesDepart) {
        this.villesDepart = villesDepart;
    }

    public String getVilleArrivee() {
        return villeArrivee;
    }

    public void setVilleArrivee(String villeArrivee) {
        this.villeArrivee = villeArrivee;
    }

    public LocalDate getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(LocalDate dateDepart) {
        this.dateDepart = dateDepart;
    }

    public int getNombreSiegesTotal() {
        return nombreSiegesTotal;
    }

    public void setNombreSiegesTotal(int nombreSiegesTotal) {
        this.nombreSiegesTotal = nombreSiegesTotal;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}
