package com.example.auth_service.Controlleur;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.auth_service.Model.Utilisateur;
import com.example.auth_service.Service.AuthentificationService;

@RestController
@RequestMapping("/api/auth")
public class AuthentificationController {

    private final AuthentificationService authService;

    public AuthentificationController(AuthentificationService authService) {
        this.authService = authService;
    }

    public record UtilisateurResponse(String id, String nomComplet, String email) {}

    public record InscriptionRequest(String nomComplet, String email, String motDePasse) {}

    public record ConnexionRequest(String email, String motDePasse) {}

    @PostMapping("/inscription")
    public ResponseEntity<UtilisateurResponse> inscription(@RequestBody InscriptionRequest request) {

        Utilisateur user = authService.inscrire(
                request.nomComplet(),
                request.email(),
                request.motDePasse()
        );

        return ResponseEntity.ok(
                new UtilisateurResponse(
                        user.getId(),
                        user.getNomComplet(),
                        user.getEmail()
                )
        );
    }

    @PostMapping("/connexion")
    public ResponseEntity<UtilisateurResponse> connexion(@RequestBody ConnexionRequest request) {

        Utilisateur user = authService.connecter(
                request.email(),
                request.motDePasse()
        );

        return ResponseEntity.ok(
                new UtilisateurResponse(
                        user.getId(),
                        user.getNomComplet(),
                        user.getEmail()
                )
        );
    }

    @GetMapping("/utilisateur/{id}")
    public ResponseEntity<UtilisateurResponse> getUtilisateur(@PathVariable String id) {

        Utilisateur user = authService.getUtilisateur(id);

        return ResponseEntity.ok(
                new UtilisateurResponse(
                        user.getId(),
                        user.getNomComplet(),
                        user.getEmail()
                )
        );
    }
}