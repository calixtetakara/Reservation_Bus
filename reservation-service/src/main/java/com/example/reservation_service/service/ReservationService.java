package com.example.reservation_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.reservation_service.dto.UserResponse;
import com.example.reservation_service.model.Reservation;
import com.example.reservation_service.model.Trajet;
import com.example.reservation_service.repository.ReservationRepository;
import com.example.reservation_service.repository.TrajetRepository;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final TrajetRepository trajetRepository;
    private final RestTemplate restTemplate;

    private final String AUTH_SERVICE_URL = "http://localhost:8081/api/auth/utilisateur/";

    public ReservationService(ReservationRepository reservationRepository,
                              TrajetRepository trajetRepository,
                              RestTemplate restTemplate) {
        this.reservationRepository = reservationRepository;
        this.trajetRepository = trajetRepository;
        this.restTemplate = restTemplate;
    }

    // 🔹 Créer une réservation
    public Reservation createReservation(String utilisateurId, String trajetId, int numeroSiege, String cleIdempotence) {

        // 1️⃣ Vérifier que l'utilisateur existe dans auth-service
        UserResponse user;
        try {
            user = restTemplate.getForObject(AUTH_SERVICE_URL + utilisateurId, UserResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération de l'utilisateur depuis auth-service : " + e.getMessage());
        }

        if (user == null) {
            throw new RuntimeException("Utilisateur non trouvé ou non connecté");
        }

        // 2️⃣ Vérifier que le trajet existe
        Trajet trajet = trajetRepository.findById(UUID.fromString(trajetId))
                .orElseThrow(() -> new RuntimeException("Trajet non trouvé"));

        // 3️⃣ Vérifier si le siège est déjà réservé
        if (reservationRepository.existsByTrajetIdAndNumeroSiege(trajetId, numeroSiege)) {
            throw new RuntimeException("Ce siège est déjà réservé");
        }

        // 4️⃣ Vérifier que le numéro de siège est valide
        if (numeroSiege < 1 || numeroSiege > trajet.getNombreSiegesTotal()) {
            throw new RuntimeException("Numéro de siège invalide pour ce trajet");
        }

        // 🔹 Créer la réservation
        Reservation reservation = new Reservation();
        reservation.setUtilisateurId(utilisateurId);
        reservation.setTrajetId(trajetId);
        reservation.setNumeroSiege(numeroSiege);
        reservation.setStatut("EN_ATTENTE");
        reservation.setCleIdempotence(cleIdempotence);

        return reservationRepository.save(reservation);
    }

    // 🔹 Liste des réservations d’un utilisateur
    public List<Reservation> getReservationsByUser(String utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId);
    }

    // 🔹 Liste des réservations pour un trajet
    public List<Reservation> getReservationsByTrajet(String trajetId) {
        return reservationRepository.findByTrajetId(trajetId);
    }

    // 🔹 Liste de tous les trajets
    public List<Trajet> getAllTrajets() {
        return trajetRepository.findAll();
    }

    // 🔹 Créer un trajet
    public Trajet createTrajet(String villesDepart, String villeArrivee, LocalDate dateDepart, int nombreSiegesTotal, double prix) {
        Trajet trajet = new Trajet();
        trajet.setVillesDepart(villesDepart);
        trajet.setVilleArrivee(villeArrivee);
        trajet.setDateDepart(dateDepart);
        trajet.setNombreSiegesTotal(nombreSiegesTotal);
        trajet.setPrix(prix);

        return trajetRepository.save(trajet);
    }

    public Reservation getReservationById(String reservationId) {
        return reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation non trouvée"));
    }
}
