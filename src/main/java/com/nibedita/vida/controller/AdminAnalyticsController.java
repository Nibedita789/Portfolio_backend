package com.nibedita.vida.controller;

import com.nibedita.vida.entity.VisitorAnalytics;
import com.nibedita.vida.service.VisitorAnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/analytics")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminAnalyticsController {

    private final VisitorAnalyticsService analyticsService;

    public AdminAnalyticsController(VisitorAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping
    public List<VisitorAnalytics> getAnalytics() {
        return analyticsService.getAllEvents();
    }
}
