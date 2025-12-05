package com.example.project.crud4;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationDTO {
    private Long userID;
    private Long eventID;
    private String notificationType;
    private LocalDateTime notificationDate;
}
