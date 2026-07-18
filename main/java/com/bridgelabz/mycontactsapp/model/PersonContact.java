package com.bridgelabz.mycontactsapp.model;

/**
 * Represents a personal contact.
 */
public class PersonContact extends Contact {

    /**
     * Default Constructor
     */
    public PersonContact() {
        super();
    }

    @Override
    public String toString() {

        return "========== PERSON CONTACT ==========\n"
                + super.toString();
    }
}