package com.example.project.crud4;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface NotificationService {
    String sendNotification(NotificationDTO notificationDTO);
    String scheduleNotification(NotificationDTO notificationDTO);
    List<Notification> getUserNotifications(Long userID);
    List<Notification> getEventNotifications(Long eventID);
    Optional<Notification> getNotification(Long notificationID);
    String deleteNotification(Long notificationID);

    
    Page<Notification> getAllNotifications(Pageable pageable);
    Page<Notification> getUserNotificationsPaged(Long userID, Pageable pageable);
    Page<Notification> getEventNotificationsPaged(Long eventID, Pageable pageable);

        List<Notification> getNotificationsByTypeContaining(String keyword);
    List<Notification> getNotificationsByTypeNot(String notificationType);
}
