package com.nibedita.vida.controller;

import com.nibedita.vida.service.AccessRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/access")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AccessVerificationController {

    private final AccessRequestService service;

    public AccessVerificationController(AccessRequestService service) {
        this.service = service;
    }

    @GetMapping("/verify/{visitorId}")
    public Map<String, Boolean> verifyAccess(@PathVariable Long visitorId) {
        boolean valid = service.hasValidAccess(visitorId);
        return Map.of("hasAccess", valid);
    }
}
