package com.example.paiement_service.controlleur;

import org.springframework.web.bind.annotation.*;
import com.example.paiement_service.model.Paiement;
import com.example.paiement_service.service.PaiementService;

import java.util.List;

@RestController
@RequestMapping("/api/paiement")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    // Créer un paiement
    @PostMapping
    public Paiement creerPaiement(@RequestParam String reservationId,
                                  @RequestParam int montant,
                                  @RequestParam String methode) {
        return paiementService.creerPaiement(reservationId, montant, methode);
    }

    // Confirmer un paiement
    @PutMapping("/confirmer/{paiementId}")
    public Paiement confirmerPaiement(@PathVariable String paiementId) {
        return paiementService.confirmerPaiement(paiementId);
    }

    // Lister tous les paiements
    @GetMapping
    public List<Paiement> getAllPaiements() {
        return paiementService.getAllPaiements();
    }

    // Lister les paiements d'une réservation
    @GetMapping("/reservation/{reservationId}")
    public List<Paiement> getPaiementsByReservation(@PathVariable String reservationId) {
        return paiementService.getPaiementsByReservation(reservationId);
    }
    @GetMapping("/{paiementId}")
    public Paiement getPaiementById(@PathVariable String paiementId) {
    return paiementService.getPaiementById(paiementId);
    }

    @PostMapping("/{id}/confirmer")
    public Paiement confirmer(@PathVariable String id) {
        return paiementService.confirmerPaiement(id);
    }
    
}