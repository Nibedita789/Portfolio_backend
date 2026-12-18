package com.nibedita.vida.service;

import com.nibedita.vida.entity.Notification;
import com.nibedita.vida.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification createNotification(
            String title, String message, String type) {

        Notification notification = new Notification();
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);

        return repository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public List<Notification> getUnreadNotifications() {
        return repository.findByIsReadFalseOrderByCreatedAtDesc();
    }

    public long getUnreadCount() {
        return repository.countByIsReadFalse();
    }

    public boolean markAsRead(Long id) {
        return repository.findById(id)
                .map(notification -> {
                    notification.setRead(true);
                    repository.save(notification);
                    return true;
                })
                .orElse(false);
    }
}
