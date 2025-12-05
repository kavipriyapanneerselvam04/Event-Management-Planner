package com.example.project.crud4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(allowedHeaders = "*")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;

    @PostMapping("/send")
    public String sendNotification(@RequestBody NotificationDTO notificationDTO) {
        return notificationService.sendNotification(notificationDTO);
    }

    @PostMapping("/schedule")
    public String scheduleNotification(@RequestBody NotificationDTO notificationDTO) {
        return notificationService.scheduleNotification(notificationDTO);
    }

    @GetMapping("/user/{userID}")
    public List<Notification> getUserNotifications(@PathVariable Long userID) {
        return notificationService.getUserNotifications(userID);
    }

    @GetMapping("/event/{eventID}")
    public List<Notification> getEventNotifications(@PathVariable Long eventID) {
        return notificationService.getEventNotifications(eventID);
    }

    @GetMapping("/get/{id}")
    public Optional<Notification> getNotification(@PathVariable Long id) {
        return notificationService.getNotification(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteNotification(@PathVariable Long id) {
        return notificationService.deleteNotification(id);
    }

    
    @GetMapping("/all")
    public Page<Notification> getAllNotifications(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "5") int size) {
        return notificationService.getAllNotifications(PageRequest.of(page, size));
    }

    @GetMapping("/user/{userID}/paged")
    public Page<Notification> getUserNotificationsPaged(@PathVariable Long userID,
                                                        @RequestParam(defaultValue = "0") int page,
                                                        @RequestParam(defaultValue = "5") int size) {
        return notificationService.getUserNotificationsPaged(userID, PageRequest.of(page, size));
    }

    @GetMapping("/event/{eventID}/paged")
    public Page<Notification> getEventNotificationsPaged(@PathVariable Long eventID,
                                                         @RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "5") int size) {
        return notificationService.getEventNotificationsPaged(eventID, PageRequest.of(page, size));
    }

    
    @GetMapping("/type/contains/{keyword}")
    public List<Notification> getNotificationsByTypeContaining(@PathVariable String keyword) {
        return notificationService.getNotificationsByTypeContaining(keyword);
    }

    @GetMapping("/type/not/{type}")
    public List<Notification> getNotificationsByTypeNot(@PathVariable String type) {
        return notificationService.getNotificationsByTypeNot(type);
    }
}
