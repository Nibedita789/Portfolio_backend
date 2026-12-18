package com.nibedita.vida.controller;

import com.nibedita.vida.service.AdminUserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminPasswordController {

    private final AdminUserService adminUserService;

    public AdminPasswordController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @PutMapping("/change-password")
    public MessageResponse changePassword(
            @RequestBody PasswordRequest request,
            HttpSession session) {

        String email = (String) session.getAttribute("ADMIN_EMAIL");

        if (email == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Admin login required"
            );
        }

        if (request == null
                || request.currentPassword() == null
                || request.currentPassword().isBlank()
                || request.newPassword() == null
                || request.newPassword().length() < 12) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Enter your current password and a new password of at least 12 characters"
            );
        }

        boolean changed = adminUserService.changePassword(
                email,
                request.currentPassword(),
                request.newPassword()
        );

        if (!changed) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Current password is incorrect"
            );
        }

        session.invalidate();

        return new MessageResponse(
                "Password changed successfully. Please login again."
        );
    }

    public record PasswordRequest(
            String currentPassword,
            String newPassword
    ) {}

    public record MessageResponse(String message) {}
}
