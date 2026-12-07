package com.IhorHliebov.server.model.users;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "password_reset_token")
public class PasswordResetToken {

    @Id
    private String id;

    private String email;

    private String tokenHash;

    private Instant expiresAt;
}
