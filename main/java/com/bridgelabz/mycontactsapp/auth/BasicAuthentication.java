package com.bridgelabz.mycontactsapp.auth;

import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.repository.UserRepository;
import com.bridgelabz.mycontactsapp.util.PasswordUtil;

import java.util.Optional;

/**
 * Basic Authentication Strategy
 *
 * Authenticates users using Email and Password.
 */
public class BasicAuthentication implements AuthenticationStrategy {

    /**
     * Authenticate the user using email and password.
     */
    @Override
    public Optional<User> authenticate(String email,
                                       String password,
                                       UserRepository repository) {

        // Search user using email
        Optional<User> optionalUser = repository.findByEmail(email);

        // If user is not found
        if (optionalUser.isEmpty()) {
            return Optional.empty();
        }

        // Retrieve the user object
        User user = optionalUser.get();

        // Hash the entered password
        String hashedPassword = PasswordUtil.hashPassword(password);

        // Compare stored password with entered password
        if (user.getPassword().equals(hashedPassword)) {

            return Optional.of(user);
        }

        return Optional.empty();
    }
}