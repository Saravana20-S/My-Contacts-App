package com.bridgelabz.mycontactsapp.service;


import com.bridgelabz.mycontactsapp.builder.ContactBuilder;
import com.bridgelabz.mycontactsapp.factory.ContactFactory;
import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.EmailAddress;
import com.bridgelabz.mycontactsapp.model.PhoneNumber;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;


/**
 * Service class responsible for contact operations.
 *
 * Handles:
 * - Creating contacts
 * - Saving contacts
 */
public class ContactService {


    private final ContactRepository repository;


    /**
     * Constructor injection.
     *
     * @param repository Contact Repository
     */
    public ContactService(ContactRepository repository) {

        this.repository = repository;
    }



    /**
     * Creates a new contact.
     *
     * @param contactType PERSON / ORGANIZATION
     * @param name Contact name
     * @param phoneNumber Phone number
     * @param email Email address
     * @param address Address
     * @param notes Notes
     *
     * @return Created Contact
     */
    public Contact createContact(
            String contactType,
            String name,
            PhoneNumber phoneNumber,
            EmailAddress email,
            String address,
            String notes
    ) {



        // Factory creates correct contact type
        Contact contact =
                ContactFactory.createContact(contactType);



        // Builder adds contact details
        contact =
                new ContactBuilder()

                        .setName(name)

                        .addPhoneNumber(phoneNumber)

                        .addEmailAddress(email)

                        .setAddress(address)

                        .setNotes(notes)

                        .build(contact);



        // Store contact in repository
        repository.addContact(contact);



        return contact;
    }
}