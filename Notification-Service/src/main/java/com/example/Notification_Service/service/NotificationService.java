package com.example.Notification_Service.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.Notification_Service.dto.PaiementResponse;
import com.example.Notification_Service.model.Notification;
import com.example.Notification_Service.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final RestTemplate restTemplate;

    private final String PAIEMENT_SERVICE_URL = "http://localhost:8083/api/paiement/";

    public NotificationService(NotificationRepository notificationRepository,
                               RestTemplate restTemplate) {
        this.notificationRepository = notificationRepository;
        this.restTemplate = restTemplate;
    }

    public Notification envoyerNotification(String paiementId) {

        PaiementResponse paiement = restTemplate.getForObject(
                PAIEMENT_SERVICE_URL + paiementId,
                PaiementResponse.class
        );

        if (paiement == null || !paiement.getStatut().equals("CONFIRME")) {
            throw new RuntimeException("Paiement non confirmé");
        }

        Notification notification = new Notification();
        notification.setReservationId(paiement.getReservationId());
        notification.setMessage("Votre paiement a été confirmé !");
        notification.setCanal("EMAIL");
        notification.setStatut("ENVOYEE");

        return notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsByReservation(String reservationId){
        return notificationRepository.findByReservationId(reservationId);
    }
}