package com.IhorHliebov.server.service;

import com.IhorHliebov.server.config.JwtService;
import com.IhorHliebov.server.controller.users.AuthenticationRequest;
import com.IhorHliebov.server.controller.users.AuthenticationResponse;
import com.IhorHliebov.server.controller.users.RegisterRequest;
import com.IhorHliebov.server.model.users.Role;
import com.IhorHliebov.server.model.users.User;
import com.IhorHliebov.server.dto.settings.UserInfoResponse;
import com.IhorHliebov.server.model.users.PasswordResetToken;
import com.IhorHliebov.server.repository.users.PasswordResetTokenRepository;
import com.IhorHliebov.server.repository.users.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsersRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordResetTokenRepository resetTokens;
    private final PasswordResetMailer passwordResetMailer;
    private final SecureRandom secureRandom = new SecureRandom();

    public AuthenticationResponse register(RegisterRequest request) {
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        var user = User.builder()
                .firstName(request.getFirstName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();
        repository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
        ));

        var user = repository.findByEmail(request.getEmail())
                        .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public void requestPasswordReset(String email) {
        if (!passwordResetMailer.isConfigured()) {
            throw new IllegalStateException("Mail is not configured");
        }
        if (email == null || email.isBlank()) {
            return;
        }
        var user = repository.findByEmail(email.trim());
        if (user.isEmpty()) {
            return;
        }
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        String rawToken = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

        resetTokens.deleteByEmail(user.get().getEmail());
        PasswordResetToken token = new PasswordResetToken();
        token.setEmail(user.get().getEmail());
        token.setTokenHash(sha256(rawToken));
        token.setExpiresAt(Instant.now().plus(30, ChronoUnit.MINUTES));
        resetTokens.save(token);
        passwordResetMailer.sendResetLink(user.get().getEmail(), rawToken);
    }

    public void resetPassword(String rawToken, String newPassword) {
        if (rawToken == null || rawToken.isBlank()) {
            throw new IllegalArgumentException("Reset link is invalid or expired");
        }
        if (newPassword == null || newPassword.length() < 6) {
            throw new IllegalArgumentException("Password is too short");
        }
        PasswordResetToken token = resetTokens.findByTokenHash(sha256(rawToken))
                .orElseThrow(() -> new IllegalArgumentException("Reset link is invalid or expired"));
        if (token.getExpiresAt() == null || token.getExpiresAt().isBefore(Instant.now())) {
            resetTokens.delete(token);
            throw new IllegalArgumentException("Reset link is invalid or expired");
        }
        var user = repository.findByEmail(token.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Reset link is invalid or expired"));
        user.setPassword(passwordEncoder.encode(newPassword));
        repository.save(user);
        resetTokens.delete(token);
    }

    private static String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new IllegalStateException("Could not create reset token");
        }
    }

    public void deleteCurrentAccount() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || auth.getName().isBlank()) {
            throw new IllegalArgumentException("Not authenticated");
        }

        var user = repository.findByEmail(auth.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        repository.delete(user);
    }

    public UserInfoResponse currentUser() {
        var user = currentAccount();
        return new UserInfoResponse(user.getId(), user.getFirstName(), user.getEmail(), false);
    }

    public UserInfoResponse updateFirstName(String firstName) {
        String name = firstName == null ? "" : firstName.trim();
        if (name.length() < 2) {
            throw new IllegalArgumentException("Name is too short");
        }
        var user = currentAccount();
        user.setFirstName(name);
        repository.save(user);
        return new UserInfoResponse(user.getId(), user.getFirstName(), user.getEmail(), false);
    }

    private User currentAccount() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || auth.getName().isBlank()
                || "anonymousUser".equals(auth.getName())) {
            throw new IllegalArgumentException("Not authenticated");
        }
        return repository.findByEmail(auth.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
