package com.bridgelabz.mycontactsapp.auth;

import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.repository.UserRepository;

import java.util.Optional;

/**
 * Strategy Interface
 *
 * This interface defines a common authentication method.
 * Different authentication techniques (Basic, OAuth, etc.)
 * will implement this interface.
 */
public interface AuthenticationStrategy {

    /**
     * Authenticates a user.
     *
     * @param email User email
     * @param password User password
     * @param repository Repository containing registered users
     * @return Optional<User> if authentication succeeds
     */
    Optional<User> authenticate(String email,
                                String password,
                                UserRepository repository);

}