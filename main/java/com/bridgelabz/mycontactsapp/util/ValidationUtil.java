package com.bridgelabz.mycontactsapp.util;

import java.util.regex.Pattern;

/**
 * Utility class for validating user inputs.
 */
public class ValidationUtil {

    /**
     * Regular Expression for email validation.
     */
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    /**
     * Regular Expression for password validation.
     *
     * Rules:
     * - Minimum 8 characters
     * - At least one uppercase letter
     * - At least one lowercase letter
     * - At least one digit
     */
    private static final String PASSWORD_REGEX =
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$";

    /**
     * Validate email.
     *
     * @param email Email entered by user
     * @return true if valid
     */
    public static boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    /**
     * Validate password.
     *
     * @param password Password entered by user
     * @return true if valid
     */
    public static boolean isValidPassword(String password) {
        return Pattern.matches(PASSWORD_REGEX, password);
    }
}