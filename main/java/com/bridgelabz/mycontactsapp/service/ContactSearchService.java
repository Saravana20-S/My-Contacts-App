package com.bridgelabz.mycontactsapp.service;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;
import com.bridgelabz.mycontactsapp.search.EmailSearchHandler;
import com.bridgelabz.mycontactsapp.search.NameSearchHandler;
import com.bridgelabz.mycontactsapp.search.PhoneSearchHandler;
import com.bridgelabz.mycontactsapp.search.SearchHandler;
import com.bridgelabz.mycontactsapp.search.TagSearchHandler;

import java.util.List;

/**
 * Handles all contact searching operations.
 *
 * Uses:
 * 1. Specification Pattern
 * 2. Chain of Responsibility Pattern
 */
public class ContactSearchService {

    private ContactRepository repository;

    private SearchHandler searchChain;

    /**
     * Constructor
     *
     * @param repository Contact Repository
     */
    public ContactSearchService(ContactRepository repository) {

        this.repository = repository;

        buildSearchChain();
    }

    /**
     * Creates the Chain of Responsibility.
     */
    private void buildSearchChain() {

        SearchHandler nameHandler =
                new NameSearchHandler();

        SearchHandler phoneHandler =
                new PhoneSearchHandler();

        SearchHandler emailHandler =
                new EmailSearchHandler();

        SearchHandler tagHandler =
                new TagSearchHandler();

        nameHandler.setNextHandler(phoneHandler);

        phoneHandler.setNextHandler(emailHandler);

        emailHandler.setNextHandler(tagHandler);

        searchChain = nameHandler;
    }

    /**
     * Searches contacts.
     *
     * @param keyword Search keyword
     * @return Matching Contacts
     */
    public List<Contact> search(String keyword) {

        return searchChain.search(

                repository.getAllContacts(),

                keyword);

    }

}