package com.bridgelabz.mycontactsapp.repository;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository class responsible for
 * storing Contact objects.
 */
public class ContactRepository {

    // In-memory contact storage
    private final List<Contact> contacts;

    /**
     * Constructor
     */
    public ContactRepository() {

        contacts = new ArrayList<>();
    }

    /**
     * Adds a contact.
     *
     * @param contact Contact object
     */
    public void addContact(Contact contact) {

        contacts.add(contact);
    }

    /**
     * Returns only active contacts.
     *
     * Soft deleted contacts
     * are not returned.
     *
     * @return active contacts
     */
    public List<Contact> getAllContacts() {

        List<Contact> activeContacts =
                new ArrayList<>();

        for (Contact contact : contacts) {

            if (!contact.isDeleted()) {

                activeContacts.add(contact);
            }
        }

        return activeContacts;
    }

    /**
     * Returns deleted contacts.
     *
     * @return deleted contacts
     */
    public List<Contact> getDeletedContacts() {

        List<Contact> deletedContacts =
                new ArrayList<>();

        for (Contact contact : contacts) {

            if (contact.isDeleted()) {

                deletedContacts.add(contact);
            }
        }

        return deletedContacts;
    }

    /**
     * Finds contact by UUID.
     *
     * @param id contact id
     * @return Optional<Contact>
     */
    public Optional<Contact> findById(UUID id) {

        for (Contact contact : contacts) {

            if (contact.getContactId().equals(id)) {

                return Optional.of(contact);
            }
        }

        return Optional.empty();
    }

    /**
     * Performs Soft Delete.
     *
     * Contact remains in memory.
     *
     * @param id contact id
     */
    public void softDelete(UUID id) {

        Optional<Contact> optional =
                findById(id);

        if (optional.isPresent()) {

            optional.get().setDeleted(true);
        }
    }

    /**
     * Performs Hard Delete.
     *
     * Removes contact permanently.
     *
     * @param id contact id
     */
    public void hardDelete(UUID id) {

        contacts.removeIf(
                contact ->
                        contact.getContactId()
                                .equals(id)
        );
    }

}