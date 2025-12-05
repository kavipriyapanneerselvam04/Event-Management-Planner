package com.example.project.crud4;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notificationID")
    private Long notificationID;

    @Column(name = "userID", nullable = false)
    private Long userID;

    @Column(name = "eventID", nullable = false)
    private Long eventID;

    @Column(name = "notificationType", nullable = false)
    private String notificationType; 

    @Column(name = "notificationDate", nullable = false)
    private LocalDateTime notificationDate;
}
