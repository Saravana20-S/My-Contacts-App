package com.bridgelabz.mycontactsapp.model;

/**
 * Represents an organization contact.
 */
public class OrganizationContact extends Contact {

    /**
     * Default Constructor
     */
    public OrganizationContact() {
        super();
    }

    @Override
    public String toString() {

        return "======= ORGANIZATION CONTACT =======\n"
                + super.toString();
    }
}