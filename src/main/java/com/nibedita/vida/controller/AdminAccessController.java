package com.nibedita.vida.controller;

import com.nibedita.vida.service.AccessRequestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/access-requests")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminAccessController {

    private final AccessRequestService accessRequestService;

    public AdminAccessController(AccessRequestService accessRequestService) {
        this.accessRequestService = accessRequestService;
    }

    @GetMapping("/pending")
    public Object getPendingRequests() {
        return accessRequestService.getPendingRequests();
    }

    @PutMapping("/{id}/review")
    public Object reviewRequest(
            @PathVariable Long id,
            @RequestParam String decision,
            @RequestParam(defaultValue = "24") int accessHours) {
        return accessRequestService.reviewRequest(id, decision, accessHours);
    }
}
