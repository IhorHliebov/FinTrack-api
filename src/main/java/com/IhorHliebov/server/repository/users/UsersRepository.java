package com.IhorHliebov.server.repository.users;

import com.IhorHliebov.server.model.users.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UsersRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);
}
