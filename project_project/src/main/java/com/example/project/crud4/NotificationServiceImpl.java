package com.example.project.crud4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class NotificationServiceImpl implements NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public String sendNotification(NotificationDTO notificationDTO) {
        Notification notification = new Notification();
        notification.setUserID(notificationDTO.getUserID());
        notification.setEventID(notificationDTO.getEventID());
        notification.setNotificationType(notificationDTO.getNotificationType());
        notification.setNotificationDate(notificationDTO.getNotificationDate());
        notificationRepository.save(notification);
        return "Notification sent successfully";
    }

    @Override
    public String scheduleNotification(NotificationDTO notificationDTO) {
        Notification notification = new Notification();
        notification.setUserID(notificationDTO.getUserID());
        notification.setEventID(notificationDTO.getEventID());
        notification.setNotificationType(notificationDTO.getNotificationType());
        notification.setNotificationDate(notificationDTO.getNotificationDate());
        notificationRepository.save(notification);
        return "Notification scheduled successfully";
    }

    @Override
    public List<Notification> getUserNotifications(Long userID) {
        return notificationRepository.findByUserID(userID);
    }

    @Override
    public List<Notification> getEventNotifications(Long eventID) {
        return notificationRepository.findByEventID(eventID);
    }

    @Override
    public Optional<Notification> getNotification(Long notificationID) {
        return notificationRepository.findById(notificationID);
    }

    @Override
    public String deleteNotification(Long notificationID) {
        if (notificationRepository.existsById(notificationID)) {
            notificationRepository.deleteById(notificationID);
            return "Notification deleted successfully";
        }
        return "Notification not found";
    }

   
    @Override
    public Page<Notification> getAllNotifications(Pageable pageable) {
        return notificationRepository.findAll(pageable);
    }

    @Override
    public Page<Notification> getUserNotificationsPaged(Long userID, Pageable pageable) {
        return notificationRepository.findByUserID(userID, pageable);
    }

    @Override
    public Page<Notification> getEventNotificationsPaged(Long eventID, Pageable pageable) {
        return notificationRepository.findByEventID(eventID, pageable);
    }

   
    @Override
    public List<Notification> getNotificationsByTypeContaining(String keyword) {
        return notificationRepository.findByNotificationTypeContaining(keyword);
    }

    @Override
    public List<Notification> getNotificationsByTypeNot(String notificationType) {
        return notificationRepository.findByNotificationTypeNot(notificationType);
    }
}
