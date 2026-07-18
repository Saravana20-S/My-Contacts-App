package com.bridgelabz.mycontactsapp.builder;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.EmailAddress;
import com.bridgelabz.mycontactsapp.model.PhoneNumber;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder class for creating Contact objects.
 *
 * This class follows the Builder Design Pattern
 * by constructing a Contact object step by step.
 */
public class ContactBuilder {

    // Contact details
    private String name;
    private List<PhoneNumber> phoneNumbers = new ArrayList<>();
    private List<EmailAddress> emailAddresses = new ArrayList<>();
    private String address;
    private String notes;

    /**
     * Set contact name.
     */
    public ContactBuilder setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Add a phone number.
     */
    public ContactBuilder addPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumbers.add(phoneNumber);
        return this;
    }

    /**
     * Add an email address.
     */
    public ContactBuilder addEmailAddress(EmailAddress emailAddress) {
        this.emailAddresses.add(emailAddress);
        return this;
    }

    /**
     * Set address.
     */
    public ContactBuilder setAddress(String address) {
        this.address = address;
        return this;
    }

    /**
     * Set notes.
     */
    public ContactBuilder setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    /**
     * Builds the given Contact object.
     *
     * @param contact PersonContact or OrganizationContact
     * @return Completed Contact object
     */
    public Contact build(Contact contact) {

        contact.setName(name);
        contact.setPhoneNumbers(phoneNumbers);
        contact.setEmailAddresses(emailAddresses);
        contact.setAddress(address);
        contact.setNotes(notes);

        return contact;
    }
}