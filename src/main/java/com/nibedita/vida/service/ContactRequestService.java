package com.nibedita.vida.service;

import com.nibedita.vida.entity.ContactRequest;
import com.nibedita.vida.repository.ContactRequestRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ContactRequestService {

    private static final Logger logger = LoggerFactory.getLogger(ContactRequestService.class);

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
        request.setName(request.getName().trim());
        request.setEmail(request.getEmail().trim());
        request.setMessage(request.getMessage().trim());

        ContactRequest saved = repository.save(request);

        try {
            notificationService.createNotification(
                    "New Contact Request",
                    "Name: " + saved.getName()
                            + "\nEmail: " + saved.getEmail()
                            + "\nMessage: " + saved.getMessage(),
                    "CONTACT_REQUEST");
        } catch (RuntimeException ex) {
            logger.error("Failed to create dashboard notification for contact request {}", saved.getId(), ex);
        }

        if (adminEmail != null && !adminEmail.isBlank()) {
            try {
                emailService.sendNotification(
                        adminEmail.trim(),
                        "New Portfolio Contact Request",
                        "Name: " + saved.getName()
                                + "\nEmail: " + saved.getEmail()
                                + "\nMessage: " + saved.getMessage());
            } catch (RuntimeException ex) {
                logger.error("Failed to send admin email for contact request {}", saved.getId(), ex);
            }
        }

        return saved;
    }
}
