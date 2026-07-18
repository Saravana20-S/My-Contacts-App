package com.bridgelabz.mycontactsapp.model;

/**
 * Represents a phone number of a contact.
 *
 * A contact can have multiple phone numbers.
 * Example:
 * Mobile
 * Home
 * Office
 */
public class PhoneNumber {

    // Type of phone number
    private String type;

    // Actual phone number
    private String number;

    /**
     * Parameterized Constructor
     *
     * @param type Phone type
     * @param number Phone number
     */
    public PhoneNumber(String type, String number) {
        this.type = type;
        this.number = number;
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
    public String getNumber() {
        return number;
    }

    // Setter
    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return type + " : " + number;
    }
}