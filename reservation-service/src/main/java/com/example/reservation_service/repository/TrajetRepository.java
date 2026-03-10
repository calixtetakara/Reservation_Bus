package com.example.reservation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.reservation_service.model.Trajet;
import java.util.UUID;

public interface TrajetRepository extends JpaRepository<Trajet, UUID> {
}