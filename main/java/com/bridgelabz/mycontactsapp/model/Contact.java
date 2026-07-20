package com.bridgelabz.mycontactsapp.model;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.*;

import com.bridgelabz.mycontactsapp.tag.Tag;

/**
 * Parent class for all contact types.
 *
 * Common properties are stored here.
 */
public class Contact {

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

    private boolean deleted;

    private Set<Tag> tags =
            new HashSet<>();

    private int contactCount;

    private OffsetDateTime createdDate;

    /**
     * Default Constructor
     */
    public Contact() {

        contactId = UUID.randomUUID();

        phoneNumbers = new ArrayList<>();

        emailAddresses = new ArrayList<>();

        createdAt = LocalDateTime.now();

        updatedAt = LocalDateTime.now();

        deleted = false;
    }


    /**
     * Copy Constructor
     *
     * Creates deep copy of Contact object.
     *
     * Used by Memento Pattern.
     */
    public Contact(Contact contact){


        this.contactId =
                UUID.randomUUID();



        this.name =
                contact.name;



        this.phoneNumbers =
                new ArrayList<>();


        contact.phoneNumbers
                .forEach(phone -> {


                    this.phoneNumbers.add(
                            new PhoneNumber(
                                    phone.getType(),
                                    phone.getNumber()));

                });



        this.emailAddresses =
                new ArrayList<>();


        contact.emailAddresses
                .forEach(email -> {


                    this.emailAddresses.add(
                            new EmailAddress(
                                    email.getType(),
                                    email.getEmail()));

                });



        this.address =
                contact.address;


        this.notes =
                contact.notes;


        this.createdAt =
                contact.createdAt;


        this.updatedAt =
                LocalDateTime.now();

    }


    // Getters & Setters

    public UUID getContactId() {
        return contactId;
    }

    public String getName() {
        return name;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setName(String name) {
        this.name = name;
        updatedAt = LocalDateTime.now();
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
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
                "\nUpdated At     : " + updatedAt +
                "\nDeleted : " + deleted;
    }



    public int getContactCount() {
        return contactCount;
    }

    public void setContactCount(int contactCount) {
        this.contactCount = contactCount;
    }


    public OffsetDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(OffsetDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public void setTags(Set<Tag> tags) {
        this.tags = tags;
    }
}