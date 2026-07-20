package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.List;

/**
 * Strategy Interface
 *
 * Every sorting algorithm implements this.
 */
public interface SortStrategy {

    /**
     * Sort contacts.
     *
     * @param contacts Contact List
     * @return Sorted Contacts
     */
    List<Contact> sort(List<Contact> contacts);

}