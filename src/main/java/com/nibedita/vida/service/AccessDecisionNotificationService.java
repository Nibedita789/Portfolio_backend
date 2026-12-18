package com.nibedita.vida.service;

import com.nibedita.vida.entity.AccessRequest;
import com.nibedita.vida.repository.AccessRequestRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Service;

@Service
public class AccessDecisionNotificationService {

    private static final Logger logger =
            LoggerFactory.getLogger(AccessDecisionNotificationService.class);

    private final AccessRequestRepository accessRequestRepository;
    private final EmailService emailService;

    public AccessDecisionNotificationService(
            AccessRequestRepository accessRequestRepository,
            EmailService emailService) {
        this.accessRequestRepository = accessRequestRepository;
        this.emailService = emailService;
    }

    public void sendDecisionNotification(Long requestId) {

        AccessRequest request = accessRequestRepository
                .findById(requestId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Access request not found"));

        if (request.getVisitor() == null
                || request.getVisitor().getEmail() == null
                || request.getVisitor().getEmail().isBlank()) {
            logger.warn("Visitor email missing for access request ID: {}", requestId);
            return;
        }

        String email = request.getVisitor().getEmail();
        String status = request.getStatus();

        String message;

        if ("APPROVED".equals(status)) {
            message = "Your portfolio access request has been approved. "
                    + "Your access is valid until: " + request.getExpiresAt();
        } else if ("REJECTED".equals(status)) {
            message = "Your portfolio access request has been rejected.";
        } else {
            logger.warn("Unknown access decision status for request ID: {}", requestId);
            return;
        }

        try {
            emailService.sendNotification(
                    email,
                    "Portfolio Access Request Update",
                    message
            );
        } catch (MailException exception) {
            logger.error(
                    "Could not send access decision email for request ID: {}",
                    requestId,
                    exception
            );
        }
    }
}
