package com.example.emailservices.MVC;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmail(User user) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(user.getEmail());
            message.setSubject("Welcome " + user.getUsername());
            message.setText("Hello " + user.getUsername() + ", your account is created successfully!");

            mailSender.send(message);

            log.info("Email sent to {}", user.getEmail());

        } catch (Exception e) {
            log.error("Error sending email: {}", e.getMessage());
        }
    }
}