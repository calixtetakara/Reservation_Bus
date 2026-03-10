package com.example.Notification_Service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Notification_Service.model.Notification;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, String> {

    List<Notification> findByReservationId(String reservationId);
}