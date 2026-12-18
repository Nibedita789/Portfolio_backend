package com.nibedita.vida.controller;

import com.nibedita.vida.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/notifications")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminNotificationController {

    private final NotificationService notificationService;

    public AdminNotificationController(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public Object getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    @GetMapping("/unread")
    public Object getUnreadNotifications() {
        return notificationService.getUnreadNotifications();
    }

    @GetMapping("/unread-count")
    public Map<String, Long> getUnreadCount() {
        return Map.of(
                "unreadCount",
                notificationService.getUnreadCount()
        );
    }

    @PutMapping("/{id}/read")
    public Map<String, Object> markAsRead(@PathVariable Long id) {
        boolean updated = notificationService.markAsRead(id);

        return Map.of(
                "success", updated,
                "message", updated
                        ? "Notification marked as read"
                        : "Notification not found"
        );
    }
}
