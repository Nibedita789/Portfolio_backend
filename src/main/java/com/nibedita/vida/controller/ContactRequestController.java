package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ContactRequest;
import com.nibedita.vida.service.ContactRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "https://nibedita789.github.io")
public class ContactRequestController {

    private final ContactRequestService contactRequestService;

    public ContactRequestController(
            ContactRequestService contactRequestService) {
        this.contactRequestService = contactRequestService;
    }

    @PostMapping
    public Map<String, Object> submitContactRequest(
            @RequestBody ContactRequest request) {

        if (request == null
                || request.getName() == null
                || request.getName().isBlank()
                || request.getEmail() == null
                || request.getEmail().isBlank()
                || request.getMessage() == null
                || request.getMessage().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Name, email and message are required"
            );
        }

        ContactRequest saved =
                contactRequestService.saveRequest(request);

        return Map.of(
                "success", true,
                "message", "Your contact request has been submitted successfully.",
                "id", saved.getId()
        );
    }
}
