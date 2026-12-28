package com.nibedita.vida.service;

import com.nibedita.vida.entity.AccessRequest;
import com.nibedita.vida.entity.Visitor;
import com.nibedita.vida.repository.AccessRequestRepository;
import com.nibedita.vida.repository.VisitorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
public class AccessRequestService {

    private static final Logger logger = LoggerFactory.getLogger(AccessRequestService.class);

    private final AccessRequestRepository repository;
    private final VisitorRepository visitorRepository;
    private final AccessDecisionNotificationService notificationService;
    private final NotificationService dashboardNotificationService;
    private final EmailService emailService;

    @Value("${vida.admin.email:}")
    private String adminEmail;

    public AccessRequestService(
            AccessRequestRepository repository,
            VisitorRepository visitorRepository,
            AccessDecisionNotificationService notificationService,
            NotificationService dashboardNotificationService,
            EmailService emailService) {
        this.repository = repository;
        this.visitorRepository = visitorRepository;
        this.notificationService = notificationService;
        this.dashboardNotificationService = dashboardNotificationService;
        this.emailService = emailService;
    }

    @Transactional
    public AccessRequest createRequest(Long visitorId, String reason) {
        if (visitorId == null) {
            throw new IllegalArgumentException("Visitor ID is required");
        }
        if (reason == null || reason.isBlank() || reason.trim().length() > 1000) {
            throw new IllegalArgumentException("Reason must contain 1 to 1000 characters");
        }

        Visitor visitor = visitorRepository.findById(visitorId)
                .orElseThrow(() -> new IllegalArgumentException("Visitor not found"));

        AccessRequest request = new AccessRequest();
        request.setVisitor(visitor);
        request.setReason(reason.trim());
        request.setStatus("PENDING");

        AccessRequest saved = repository.save(request);

        dashboardNotificationService.createNotification(
                "New Private Access Request",
                "Visitor: " + visitor.getName()
                        + "\nEmail: " + visitor.getEmail()
                        + "\nReason: " + saved.getReason(),
                "ACCESS_REQUEST");

        if (adminEmail != null && !adminEmail.isBlank()) {
            try {
                emailService.sendNotification(
                        adminEmail,
                        "New Private Access Request",
                        "Visitor: " + visitor.getName()
                                + "\nEmail: " + visitor.getEmail()
                                + "\nReason: " + saved.getReason()
                                + "\nStatus: PENDING");
            } catch (MailException ex) {
                logger.error("Access request email failed: {}", ex.getMessage(), ex);
            }
        }
        return saved;
    }

    public List<AccessRequest> getPendingRequests() {
        return repository.findByStatus("PENDING");
    }

    @Transactional
    public AccessRequest reviewRequest(Long id, String decision, int accessHours) {
        AccessRequest request = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));

        if (!"PENDING".equals(request.getStatus())) {
            throw new IllegalStateException("Request already reviewed");
        }

        String normalizedDecision = decision == null
                ? ""
                : decision.trim().toUpperCase(Locale.ROOT);

        if ("APPROVED".equals(normalizedDecision) || "APPROVE".equals(normalizedDecision)) {
            if (accessHours < 1 || accessHours > 168) {
                throw new IllegalArgumentException("Duration must be 1 to 168 hours");
            }
            request.setStatus("APPROVED");
            request.setExpiresAt(LocalDateTime.now().plusHours(accessHours));
        } else if ("REJECTED".equals(normalizedDecision)
                || "REJECT".equals(normalizedDecision)
                || "DENY".equals(normalizedDecision)
                || "DENIED".equals(normalizedDecision)) {
            request.setStatus("REJECTED");
            request.setExpiresAt(null);
        } else {
            throw new IllegalArgumentException("Invalid decision: " + decision);
        }

        request.setReviewedAt(LocalDateTime.now());
        AccessRequest saved = repository.save(request);

        try {
            dashboardNotificationService.createNotification(
                    "Access Request " + saved.getStatus(),
                    "Visitor: " + saved.getVisitor().getName()
                            + "\nEmail: " + saved.getVisitor().getEmail()
                            + "\nStatus: " + saved.getStatus(),
                    "ACCESS_DECISION");
        } catch (RuntimeException ex) {
            logger.error("Dashboard notification failed for access request {}", saved.getId(), ex);
        }

        try {
            notificationService.sendDecisionNotification(saved.getId());
        } catch (RuntimeException ex) {
            logger.error("Decision notification failed for access request {}", saved.getId(), ex);
        }

        return saved;
    }

    public boolean hasValidAccess(Long visitorId) {
        if (visitorId == null) {
            return false;
        }

        return repository
                .findFirstByVisitor_IdAndStatusOrderByExpiresAtDesc(visitorId, "APPROVED")
                .map(request -> request.getExpiresAt() != null
                        && request.getExpiresAt().isAfter(LocalDateTime.now()))
                .orElse(false);
    }
}
