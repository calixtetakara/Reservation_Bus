package com.example.paiement_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Paiement {

    @Id
    private String id = UUID.randomUUID().toString(); // génération sûre

    private String reservationId;
    private int montant;
    private String methode;
    private String statut;
}