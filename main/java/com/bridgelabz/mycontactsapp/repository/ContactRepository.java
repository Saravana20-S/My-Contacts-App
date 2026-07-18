package com.bridgelabz.mycontactsapp.repository;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository class for managing contacts.
 *
 * Currently stores contacts in memory using ArrayList.
 * Later this can be replaced with File or Database storage.
 */
public class ContactRepository {


    // List to store all contacts
    private final List<Contact> contacts;


    /**
     * Constructor initializes contact list.
     */
    public ContactRepository() {

        contacts = new ArrayList<>();
    }


    /**
     * Adds a new contact.
     *
     * @param contact Contact object
     */
    public void addContact(Contact contact) {

        contacts.add(contact);
    }


    /**
     * Returns all contacts.
     *
     * @return List of contacts
     */
    public List<Contact> getAllContacts() {

        return contacts;
    }


    /**
     * Finds contact using UUID.
     *
     * @param id Contact ID
     * @return Optional Contact
     */
    public Optional<Contact> findById(UUID id) {


        for(Contact contact : contacts) {


            if(contact.getContactId().equals(id)) {

                return Optional.of(contact);
            }
        }


        return Optional.empty();
    }


    /**
     * Deletes a contact.
     *
     * @param id Contact ID
     */
    public void deleteContact(UUID id) {


        contacts.removeIf(
                contact -> contact.getContactId().equals(id)
        );
    }
}