package com.example.reservation_service.controller;

import org.springframework.web.bind.annotation.*;
import com.example.reservation_service.service.ReservationService;
import com.example.reservation_service.model.Reservation;
import com.example.reservation_service.model.Trajet;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Créer un trajet
    @PostMapping("/trajet")
    public Trajet createTrajet(@RequestParam String villesDepart,
                               @RequestParam String villeArrivee,
                               @RequestParam String dateDepart, // format YYYY-MM-DD
                               @RequestParam int nombreSiegesTotal,
                               @RequestParam double prix) {

        LocalDate date = LocalDate.parse(dateDepart);
        return reservationService.createTrajet(villesDepart, villeArrivee, date, nombreSiegesTotal, prix);
    }

    // Liste des trajets
    @GetMapping("/trajets")
    public List<Trajet> getAllTrajets() {
        return reservationService.getAllTrajets();
    }

    // Créer une réservation
    @PostMapping
    public Reservation createReservation(@RequestParam String utilisateurId,
                                         @RequestParam String trajetId,
                                         @RequestParam int numeroSiege,
                                         @RequestParam String cleIdempotence) {

        return reservationService.createReservation(utilisateurId, trajetId, numeroSiege, cleIdempotence);
    }

    // Liste des réservations d’un utilisateur
    @GetMapping("/user/{utilisateurId}")
    public List<Reservation> getReservationsByUser(@PathVariable String utilisateurId) {
        return reservationService.getReservationsByUser(utilisateurId);
    }

    // Récupérer une réservation par ID
@GetMapping("/{reservationId}")
public Reservation getReservationById(@PathVariable String reservationId) {
    return reservationService.getReservationById(reservationId);
}
}