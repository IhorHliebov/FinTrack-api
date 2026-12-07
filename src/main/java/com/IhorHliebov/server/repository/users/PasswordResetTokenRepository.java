package com.IhorHliebov.server.repository.users;

import com.IhorHliebov.server.model.users.PasswordResetToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PasswordResetTokenRepository extends MongoRepository<PasswordResetToken, String> {

    void deleteByEmail(String email);

    Optional<PasswordResetToken> findByTokenHash(String tokenHash);
}
