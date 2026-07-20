package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.List;

/**
 * Strategy Interface
 *
 * Every filtering algorithm
 * implements this interface.
 */
public interface FilterStrategy {

    /**
     * Filters contacts.
     *
     * @param contacts Contact List
     * @return Filtered Contacts
     */
    List<Contact> filter(List<Contact> contacts);

}