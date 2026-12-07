package com.IhorHliebov.server.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PasswordResetMailer {

    private final ObjectProvider<JavaMailSender> mailSender;

    @Value("${fintrack.mail.from:}")
    private String from;

    @Value("${fintrack.public-url:https://fintrack.life}")
    private String publicUrl;

    public boolean isConfigured() {
        return mailSender.getIfAvailable() != null && from != null && !from.isBlank();
    }

    public void sendResetLink(String to, String rawToken) {
        JavaMailSender sender = mailSender.getIfAvailable();
        if (sender == null || from == null || from.isBlank()) {
            throw new IllegalStateException("Mail is not configured");
        }
        String link = publicUrl.replaceAll("/$", "") + "/reset-password?token=" + rawToken;
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("FinTrack — новий пароль");
        message.setText("""
                FinTrack

                Щоб задати новий пароль, відкрийте це посилання. Воно діє 30 хвилин:
                %s

                To set a new password, open this link. It works for 30 minutes:
                %s

                Якщо ви не просили скидання, просто проігноруйте цей лист.
                If you did not ask for this, ignore this email.
                """.formatted(link, link));
        sender.send(message);
    }
}
