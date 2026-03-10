package com.example.auth_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth_service.Model.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, String> {

    Optional<Utilisateur> findByEmail(String email);

}