package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Filters contacts by Date Added.
 */
public class DateAddedFilterStrategy
        implements FilterStrategy {

    private LocalDate date;

    /**
     * Constructor
     *
     * @param date Date Added
     */
    public DateAddedFilterStrategy(
            LocalDate date) {

        this.date = date;
    }

    @Override
    public List<Contact> filter(
            List<Contact> contacts) {

        return contacts.stream()

                .filter(contact ->
                        contact.getCreatedDate()
                                .toLocalDate()
                                .equals(date))

                .collect(Collectors.toList());

    }

}