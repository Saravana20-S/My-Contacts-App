package com.bridgelabz.mycontactsapp.model;

/**
 * Represents an email address of a contact.
 *
 * A contact can have multiple email addresses.
 */
public class EmailAddress {

    // Email type
    private String type;

    // Email address
    private String email;

    /**
     * Parameterized Constructor
     *
     * @param type Email type
     * @param email Email address
     */
    public EmailAddress(String type, String email) {
        this.type = type;
        this.email = email;
    }

    // Getter
    public String getType() {
        return type;
    }

    // Setter
    public void setType(String type) {
        this.type = type;
    }

    // Getter
    public String getEmail() {
        return email;
    }

    // Setter
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return type + " : " + email;
    }
}