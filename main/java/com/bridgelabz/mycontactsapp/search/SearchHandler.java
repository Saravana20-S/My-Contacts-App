package com.bridgelabz.mycontactsapp.search;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.List;

/**
 * Abstract Handler
 *
 * Base class for Chain of Responsibility.
 */
public abstract class SearchHandler {

    // Next handler in chain
    protected SearchHandler nextHandler;

    /**
     * Set next handler.
     *
     * @param nextHandler Next Handler
     */
    public void setNextHandler(SearchHandler nextHandler) {

        this.nextHandler = nextHandler;
    }

    /**
     * Search contacts.
     *
     * @param contacts Contact List
     * @param keyword Search Value
     * @return Matching Contacts
     */
    public abstract List<Contact> search(
            List<Contact> contacts,
            String keyword);

}