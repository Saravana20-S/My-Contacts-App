package com.bridgelabz.mycontactsapp.service;

import com.bridgelabz.mycontactsapp.filter.CompositeFilter;
import com.bridgelabz.mycontactsapp.filter.SortStrategy;
import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;

import java.util.List;

/**
 * Service class responsible for
 * filtering and sorting contacts.
 *
 * Uses:
 * 1. Composite Pattern
 * 2. Strategy Pattern
 */
public class ContactFilterService {

    private ContactRepository repository;

    /**
     * Constructor
     *
     * @param repository Contact Repository
     */
    public ContactFilterService(ContactRepository repository) {

        this.repository = repository;
    }

    /**
     * Applies multiple filters.
     *
     * @param filter Composite Filter
     * @return Filtered Contacts
     */
    public List<Contact> applyFilters(
            CompositeFilter filter) {

        return filter.filter(repository.getAllContacts());

    }

    /**
     * Sorts contacts.
     *
     * @param contacts Contacts
     * @param strategy Sorting Strategy
     * @return Sorted Contacts
     */
    public List<Contact> sortContacts(
            List<Contact> contacts,
            SortStrategy strategy) {

        return strategy.sort(contacts);

    }

}