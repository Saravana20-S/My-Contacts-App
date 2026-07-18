package com.bridgelabz.mycontactsapp.service;

import com.bridgelabz.mycontactsapp.builder.UserBuilder;
import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.factory.UserFactory;
import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.util.PasswordUtil;
import com.bridgelabz.mycontactsapp.util.ValidationUtil;

/**
 * Handles all user registration operations.
 */
public class UserRegistrationService {

    /**
     * Registers a new user.
     *
     * @param name User name
     * @param email User email
     * @param password Plain password
     * @param userType FREE or PREMIUM
     * @return Registered User
     * @throws InvalidUserException if validation fails
     */
    public User registerUser(String name,
                             String email,
                             String password,
                             String userType)
            throws InvalidUserException {

        // Check if name is empty
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidUserException("Name cannot be empty.");
        }

        // Validate email
        if (!ValidationUtil.isValidEmail(email)) {
            throw new InvalidUserException("Invalid Email Address.");
        }

        // Validate password
        if (!ValidationUtil.isValidPassword(password)) {
            throw new InvalidUserException(
                    "Password must contain at least 8 characters, "
                            + "one uppercase letter, one lowercase letter and one digit.");
        }

        // Hash password before storing
        String hashedPassword = PasswordUtil.hashPassword(password);

        // Build User object
        User user = new UserBuilder()
                .setName(name)
                .setEmail(email)
                .setPassword(hashedPassword)
                .setUserType(userType.toUpperCase())
                .build();

        // Create correct User object using Factory Pattern
        return UserFactory.createUser(
                user.getUserType(),
                user.getName(),
                user.getEmail(),
                user.getPassword());
    }
}