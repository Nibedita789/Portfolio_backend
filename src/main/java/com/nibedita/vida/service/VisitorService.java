package com.nibedita.vida.service;

import com.nibedita.vida.entity.Visitor;
import com.nibedita.vida.repository.VisitorRepository;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class VisitorService {

    private final VisitorRepository visitorRepository;
    private final NotificationService notificationService;

    public VisitorService(
            VisitorRepository visitorRepository,
            NotificationService notificationService) {
        this.visitorRepository = visitorRepository;
        this.notificationService = notificationService;
    }

    public Visitor saveVisitor(Visitor visitor) {

        if (visitor == null
                || visitor.getName() == null
                || visitor.getName().isBlank()
                || visitor.getEmail() == null
                || visitor.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                    "Visitor name and email are required"
            );
        }

        visitor.setName(visitor.getName().trim());
        visitor.setEmail(
                visitor.getEmail().trim().toLowerCase(Locale.ROOT)
        );

        Visitor saved = visitorRepository.save(visitor);

        notificationService.createNotification(
                "New Portfolio Visitor",
                "Name: " + saved.getName()
                        + "\nEmail: " + saved.getEmail(),
                "NEW_VISITOR"
        );

        return saved;
    }
}
