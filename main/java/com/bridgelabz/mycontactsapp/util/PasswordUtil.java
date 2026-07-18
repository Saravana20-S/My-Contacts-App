package com.bridgelabz.mycontactsapp.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility class used for hashing passwords.
 *
 * SHA-256 hashing ensures that passwords
 * are not stored in plain text.
 */
public class PasswordUtil {

    /**
     * Convert plain password into SHA-256 hash.
     *
     * @param password Plain password
     * @return Hashed password
     */
    public static String hashPassword(String password) {

        try {

            // Create SHA-256 MessageDigest object
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            // Generate hash bytes
            byte[] hashBytes = md.digest(password.getBytes());

            // Convert bytes into hexadecimal string
            StringBuilder builder = new StringBuilder();

            for (byte b : hashBytes) {
                builder.append(String.format("%02x", b));
            }

            return builder.toString();

        } catch (NoSuchAlgorithmException e) {

            // SHA-256 always exists in Java,
            // but throw RuntimeException if something unexpected happens.
            throw new RuntimeException("Error while hashing password.");
        }
    }
}