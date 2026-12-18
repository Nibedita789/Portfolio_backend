package com.nibedita.vida.controller;

import com.nibedita.vida.repository.*;
import com.nibedita.vida.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminDashboardController {

    private final VisitorRepository visitorRepository;
    private final ContactRequestRepository contactRepository;
    private final AccessRequestRepository accessRequestRepository;
    private final VisitorAnalyticsRepository analyticsRepository;
    private final NotificationService notificationService;

    public AdminDashboardController(
            VisitorRepository visitorRepository,
            ContactRequestRepository contactRepository,
            AccessRequestRepository accessRequestRepository,
            VisitorAnalyticsRepository analyticsRepository,
            NotificationService notificationService) {
        this.visitorRepository = visitorRepository;
        this.contactRepository = contactRepository;
        this.accessRequestRepository = accessRequestRepository;
        this.analyticsRepository = analyticsRepository;
        this.notificationService = notificationService;
    }

    @GetMapping("/summary")
    public Map<String, Long> getSummary() {
        return Map.of(
                "totalVisitors", visitorRepository.count(),
                "totalContactRequests", contactRepository.count(),
                "pendingAccessRequests",
                (long) accessRequestRepository.findByStatus("PENDING").size(),
                "totalAnalyticsEvents", analyticsRepository.count(),
                "unreadNotifications", notificationService.getUnreadCount()
        );
    }
}
