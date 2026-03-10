package com.example.reservation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reservation_service.model.Reservation;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, String> {

    List<Reservation> findByUtilisateurId(String utilisateurId);
    List<Reservation> findByTrajetId(String trajetId);

    boolean existsByTrajetIdAndNumeroSiege(String trajetId, int numeroSiege);
}