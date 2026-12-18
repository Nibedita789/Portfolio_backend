package com.nibedita.vida.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminSessionController {

    @GetMapping("/session")
    public Map<String, Object> checkSession(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        boolean loggedIn = session != null &&
                Boolean.TRUE.equals(
                        session.getAttribute("ADMIN_AUTHENTICATED")
                );

        String email = loggedIn
                ? String.valueOf(session.getAttribute("ADMIN_EMAIL"))
                : "";

        return Map.of(
                "loggedIn", loggedIn,
                "email", email
        );
    }
}
