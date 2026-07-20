package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Sort Contacts by Contact Frequency.
 */
public class FrequencySortStrategy
        implements SortStrategy {

    @Override
    public List<Contact> sort(
            List<Contact> contacts) {

        return contacts.stream()

                .sorted(
                        Comparator.comparingInt(
                                        Contact::getContactCount)
                                .reversed())

                .collect(Collectors.toList());

    }

}