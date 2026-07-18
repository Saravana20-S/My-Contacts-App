package com.bridgelabz.mycontactsapp.auth;

import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.repository.UserRepository;

import java.util.Optional;

/**
 * OAuth Authentication Strategy
 *
 * This is a placeholder implementation.
 * In future use cases it can be extended
 * to authenticate using Google, GitHub,
 * Facebook, etc.
 */
public class OAuthAuthentication implements AuthenticationStrategy {

    /**
     * Dummy OAuth Authentication.
     */
    @Override
    public Optional<User> authenticate(String email,
                                       String password,
                                       UserRepository repository) {

        System.out.println("OAuth Authentication is not implemented yet.");

        return Optional.empty();
    }
}