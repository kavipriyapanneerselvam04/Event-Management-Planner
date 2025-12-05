package com.example.project.crud4;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    List<Notification> findByUserID(Long userID);
    List<Notification> findByEventID(Long eventID);

    
    Page<Notification> findAll(Pageable pageable);
    Page<Notification> findByUserID(Long userID, Pageable pageable);
    Page<Notification> findByEventID(Long eventID, Pageable pageable);

   
    List<Notification> findByNotificationTypeContaining(String keyword);
    List<Notification> findByNotificationTypeNot(String notificationType);
}
