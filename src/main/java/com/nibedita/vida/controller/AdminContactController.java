package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ContactRequest;
import com.nibedita.vida.repository.ContactRequestRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/contact-requests")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminContactController {

    private final ContactRequestRepository contactRequestRepository;

    public AdminContactController(
            ContactRequestRepository contactRequestRepository) {
        this.contactRequestRepository = contactRequestRepository;
    }

    @GetMapping
    public List<ContactRequest> getAllContactRequests() {
        return contactRequestRepository.findAll();
    }
}
