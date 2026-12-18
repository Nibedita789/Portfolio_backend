package com.nibedita.vida.service;

import com.nibedita.vida.entity.ContactRequest;
import com.nibedita.vida.repository.ContactRequestRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ContactRequestService {

    private final ContactRequestRepository repository;
    private final EmailService emailService;
    private final NotificationService notificationService;

    @Value("${vida.admin.email:}")
    private String adminEmail;

    public ContactRequestService(
            ContactRequestRepository repository,
            EmailService emailService,
            NotificationService notificationService) {
        this.repository = repository;
        this.emailService = emailService;
        this.notificationService = notificationService;
    }

    public ContactRequest saveRequest(ContactRequest request) {
        ContactRequest saved = repository.save(request);

        notificationService.createNotification(
                "New Contact Request",
                "Name: " + saved.getName()
                        + "\nEmail: " + saved.getEmail()
                        + "\nMessage: " + saved.getMessage(),
                "CONTACT_REQUEST"
        );

        if (adminEmail != null && !adminEmail.isBlank()) {
            emailService.sendNotification(
                    adminEmail,
                    "New Portfolio Contact Request",
                    "Name: " + saved.getName()
                            + "\nEmail: " + saved.getEmail()
                            + "\nMessage: " + saved.getMessage()
            );
        }

        return saved;
    }
}
