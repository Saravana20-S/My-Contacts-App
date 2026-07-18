package com.bridgelabz.mycontactsapp.auth;

import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.repository.UserRepository;

import java.util.Optional;

/**
 * Context Class for Strategy Pattern.
 *
 * Holds the authentication strategy and
 * delegates authentication to it.
 */
public class AuthenticationContext {

    // Current authentication strategy
    private AuthenticationStrategy strategy;

    /**
     * Constructor
     *
     * @param strategy Authentication strategy
     */
    public AuthenticationContext(AuthenticationStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Change authentication strategy at runtime.
     *
     * @param strategy New strategy
     */
    public void setStrategy(AuthenticationStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Authenticate the user.
     *
     * @param email User email
     * @param password User password
     * @param repository Repository
     * @return Optional<User>
     */
    public Optional<User> authenticate(String email,
                                       String password,
                                       UserRepository repository) {

        return strategy.authenticate(email, password, repository);
    }
}