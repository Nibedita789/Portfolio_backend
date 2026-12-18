package com.nibedita.vida.config;

import com.nibedita.vida.entity.AdminUser;
import com.nibedita.vida.repository.AdminUserRepository;
import com.nibedita.vida.service.AdminUserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final AdminUserRepository adminUserRepository;
    private final AdminUserService adminUserService;

    @Value("${ADMIN_EMAIL:}")
    private String adminEmail;

    @Value("${ADMIN_PASSWORD:}")
    private String adminPassword;

    public AdminInitializer(
            AdminUserRepository adminUserRepository,
            AdminUserService adminUserService) {
        this.adminUserRepository = adminUserRepository;
        this.adminUserService = adminUserService;
    }

    @Override
    public void run(String... args) {

        if (adminEmail == null || adminEmail.isBlank()
                || adminPassword == null || adminPassword.isBlank()) {
            System.out.println("Admin credentials not configured. Skipping admin initialization.");
            return;
        }

        String email = adminEmail.trim().toLowerCase(Locale.ROOT);

        if (adminUserRepository.existsByEmail(email)) {
            adminUserService.updateAdminPassword(email, adminPassword);
            System.out.println("Existing admin password synchronized from ADMIN_PASSWORD secret.");
            return;
        }

        AdminUser admin = new AdminUser();
        admin.setEmail(email);
        admin.setPasswordHash(adminPassword);
        admin.setRole("ADMIN");
        admin.setEnabled(true);

        adminUserService.createAdmin(admin);

        System.out.println("Initial admin account created successfully.");
    }
}
