package com.IhorHliebov.server.service;

import com.IhorHliebov.server.config.JwtService;
import com.IhorHliebov.server.controller.users.AuthenticationRequest;
import com.IhorHliebov.server.controller.users.AuthenticationResponse;
import com.IhorHliebov.server.controller.users.RegisterRequest;
import com.IhorHliebov.server.model.users.Role;
import com.IhorHliebov.server.model.users.User;
import com.IhorHliebov.server.dto.settings.UserInfoResponse;
import com.IhorHliebov.server.repository.users.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsersRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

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
