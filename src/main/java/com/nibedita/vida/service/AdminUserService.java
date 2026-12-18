package com.nibedita.vida.service;

import com.nibedita.vida.entity.AdminUser;
import com.nibedita.vida.repository.AdminUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminUserService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserService(
            AdminUserRepository adminUserRepository,
            PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AdminUser createAdmin(AdminUser admin) {

        if (admin.getEmail() == null || admin.getEmail().isBlank()
                || admin.getPasswordHash() == null
                || admin.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException(
                    "Admin email and password are required"
            );
        }

        String email = admin.getEmail().trim().toLowerCase();

        if (adminUserRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Admin account already exists"
            );
        }

        admin.setEmail(email);
        admin.setPasswordHash(
                passwordEncoder.encode(admin.getPasswordHash())
        );

        return adminUserRepository.save(admin);
    }

    public boolean verifyLogin(String email, String password) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return false;
        }

        return adminUserRepository.findByEmail(
                        email.trim().toLowerCase()
                )
                .filter(AdminUser::isEnabled)
                .map(admin -> passwordEncoder.matches(
                        password, admin.getPasswordHash()
                ))
                .orElse(false);
    }

    public boolean changePassword(
            String email,
            String currentPassword,
            String newPassword) {

        if (email == null || currentPassword == null
                || newPassword == null || newPassword.length() < 12) {
            return false;
        }

        return adminUserRepository.findByEmail(
                        email.trim().toLowerCase()
                )
                .filter(AdminUser::isEnabled)
                .filter(admin -> passwordEncoder.matches(
                        currentPassword, admin.getPasswordHash()
                ))
                .map(admin -> {
                    admin.setPasswordHash(
                            passwordEncoder.encode(newPassword)
                    );
                    adminUserRepository.save(admin);
                    return true;
                })
                .orElse(false);
    }

    public void updateAdminPassword(String email, String newPassword) {

        AdminUser admin = adminUserRepository.findByEmail(
                email.trim().toLowerCase()
        ).orElseThrow(() ->
                new IllegalArgumentException("Admin account not found")
        );

        admin.setPasswordHash(
                passwordEncoder.encode(newPassword)
        );

        adminUserRepository.save(admin);
    }

}
