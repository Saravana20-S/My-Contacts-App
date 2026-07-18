package com.bridgelabz.mycontactsapp.exception;

/**
 * Custom Exception class used for handling
 * invalid user registration details.
 */
public class InvalidUserException extends Exception {

    /**
     * Constructor to pass custom exception message.
     *
     * @param message Exception message
     */
    public InvalidUserException(String message) {
        super(message);
    }
}