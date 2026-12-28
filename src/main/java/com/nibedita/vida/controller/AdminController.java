    package com.nibedita.vida.controller;

    import com.nibedita.vida.service.AdminUserService;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpSession;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.server.ResponseStatusException;

    @RestController
    @RequestMapping("/api/admin")
    public class AdminController {

        private final AdminUserService adminUserService;

        public AdminController(AdminUserService adminUserService) {
            this.adminUserService = adminUserService;
        }

        @PostMapping("/login")
        public LoginResponse login(
                @RequestBody LoginRequest request,
                HttpServletRequest httpRequest) {

            if (request == null
                    || request.email() == null
                    || request.password() == null
                    || request.email().isBlank()
                    || request.password().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Email and password are required");
            }

            boolean valid = adminUserService.verifyLogin(
                    request.email().trim(),
                    request.password());

            if (!valid) {
                throw new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid email or password");
            }

            HttpSession oldSession = httpRequest.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession newSession = httpRequest.getSession(true);
            newSession.setAttribute("ADMIN_AUTHENTICATED", true);
            newSession.setAttribute("ADMIN_EMAIL", request.email().trim());

            return new LoginResponse(true, "Admin login successful");
        }

        @PostMapping("/logout")
        public LoginResponse logout(HttpSession session) {
            if (session != null) {
                session.invalidate();
            }
            return new LoginResponse(true, "Admin logged out");
        }

        @GetMapping("/me")
        public MeResponse me(HttpServletRequest httpRequest) {
            HttpSession session = httpRequest.getSession(false);
            Object authed = session != null ? session.getAttribute("ADMIN_AUTHENTICATED") : null;
            if (!Boolean.TRUE.equals(authed)) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not authenticated");
            }
            String email = (String) session.getAttribute("ADMIN_EMAIL");
            return new MeResponse(true, email);
        }

        public record MeResponse(boolean authenticated, String email) {
        }

        public record LoginRequest(String email, String password) {
        }

        public record LoginResponse(boolean success, String message) {
        }
    }
