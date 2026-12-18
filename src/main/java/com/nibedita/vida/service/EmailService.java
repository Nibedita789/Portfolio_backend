package com.nibedita.vida.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendNotification(
            String to, String subject, String message) {

        if (to == null || to.isBlank()
                || subject == null || subject.isBlank()
                || message == null || message.isBlank()) {
            throw new IllegalArgumentException(
                    "Email recipient, subject and message are required"
            );
        }

        SimpleMailMessage email = new SimpleMailMessage();
        email.setTo(to.trim());
        email.setSubject(subject.trim());
        email.setText(message);

        mailSender.send(email);
    }
}
