package com.example.paiement_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.paiement_service.model.Paiement;
import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, String> {

    List<Paiement> findByReservationId(String reservationId);
}