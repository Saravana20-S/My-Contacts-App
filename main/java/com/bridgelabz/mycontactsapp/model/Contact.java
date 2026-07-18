package com.bridgelabz.mycontactsapp.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Parent class for all contact types.
 *
 * Common properties are stored here.
 */
public abstract class Contact {

    // Unique Contact ID
    private UUID contactId;

    // Contact Name
    private String name;

    // Multiple Phone Numbers
    private List<PhoneNumber> phoneNumbers;

    // Multiple Email Addresses
    private List<EmailAddress> emailAddresses;

    // Optional Address
    private String address;

    // Optional Notes
    private String notes;

    // Created Timestamp
    private LocalDateTime createdAt;

    // Updated Timestamp
    private LocalDateTime updatedAt;

    /**
     * Default Constructor
     */
    public Contact() {

        contactId = UUID.randomUUID();

        phoneNumbers = new ArrayList<>();

        emailAddresses = new ArrayList<>();

        createdAt = LocalDateTime.now();

        updatedAt = LocalDateTime.now();
    }

    // Getters & Setters

    public UUID getContactId() {
        return contactId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        updatedAt = LocalDateTime.now();
    }

    public List<PhoneNumber> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<PhoneNumber> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        updatedAt = LocalDateTime.now();
    }

    public List<EmailAddress> getEmailAddresses() {
        return emailAddresses;
    }

    public void setEmailAddresses(List<EmailAddress> emailAddresses) {
        this.emailAddresses = emailAddresses;
        updatedAt = LocalDateTime.now();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
        updatedAt = LocalDateTime.now();
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
        updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Add a phone number.
     */
    public void addPhoneNumber(PhoneNumber phoneNumber) {
        phoneNumbers.add(phoneNumber);
        updatedAt = LocalDateTime.now();
    }

    /**
     * Add an email address.
     */
    public void addEmailAddress(EmailAddress emailAddress) {
        emailAddresses.add(emailAddress);
        updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return "Contact ID      : " + contactId +
                "\nName           : " + name +
                "\nPhone Numbers  : " + phoneNumbers +
                "\nEmail Addresses: " + emailAddresses +
                "\nAddress        : " + address +
                "\nNotes          : " + notes +
                "\nCreated At     : " + createdAt +
                "\nUpdated At     : " + updatedAt;
    }
}