package com.example.Notification_Service.controlleur;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Notification_Service.model.Notification;
import com.example.Notification_Service.service.NotificationService;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification envoyerNotification(@RequestParam String paiementId){
        return notificationService.envoyerNotification(paiementId);
    }

    @GetMapping("/reservation/{reservationId}")
    public List<Notification> getNotifications(@PathVariable String reservationId){
        return notificationService.getNotificationsByReservation(reservationId);
    }
}