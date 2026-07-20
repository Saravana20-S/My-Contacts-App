package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Filters frequently contacted users.
 */
public class FrequentlyContactedFilterStrategy
        implements FilterStrategy {

    @Override
    public List<Contact> filter(
            List<Contact> contacts) {

        return contacts.stream()

                .filter(contact ->
                        contact.getContactCount() >= 5)

                .collect(Collectors.toList());

    }

}