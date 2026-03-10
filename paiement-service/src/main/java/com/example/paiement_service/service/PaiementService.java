package com.example.paiement_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.paiement_service.model.Paiement;
import com.example.paiement_service.repository.PaiementRepository;
import com.example.paiement_service.dto.ReservationResponse;

import java.util.List;

@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final RestTemplate restTemplate;

    private final String RESERVATION_SERVICE_URL = "http://localhost:8082/api/reservation/";

    public PaiementService(PaiementRepository paiementRepository, RestTemplate restTemplate) {
        this.paiementRepository = paiementRepository;
        this.restTemplate = restTemplate;
    }

    // Créer un paiement
    public Paiement creerPaiement(String reservationId, int montant, String methode) {

        ReservationResponse reservation;
        try {
            reservation = restTemplate.getForObject(
                    RESERVATION_SERVICE_URL + reservationId,
                    ReservationResponse.class
            );
        } catch (Exception e) {
            throw new RuntimeException("Impossible de contacter reservation-service : " + e.getMessage());
        }

        if (reservation == null) {
            throw new RuntimeException("Réservation non trouvée !");
        }

        Paiement paiement = new Paiement();
        paiement.setReservationId(reservationId);
        paiement.setMontant(montant);
        paiement.setMethode(methode);
        paiement.setStatut("EN_ATTENTE");

        return paiementRepository.save(paiement);
    }

    // Confirmer le paiement
    public Paiement confirmerPaiement(String paiementId) {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new RuntimeException("Paiement non trouvé !"));

        paiement.setStatut("CONFIRME");
        return paiementRepository.save(paiement);
    }

    // Lister tous les paiements
    public List<Paiement> getAllPaiements() {
        return paiementRepository.findAll();
    }

    // Lister paiements par réservation
    public List<Paiement> getPaiementsByReservation(String reservationId) {
        return paiementRepository.findByReservationId(reservationId);
    }

    public Paiement getPaiementById(String paiementId) {
    return paiementRepository.findById(paiementId)
            .orElseThrow(() -> new RuntimeException("Paiement non trouvé"));
}

}