package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Filters contacts by Tag.
 */
public class TagFilterStrategy implements FilterStrategy {

    private String tag;

    /**
     * Constructor
     *
     * @param tag Tag Name
     */
    public TagFilterStrategy(String tag) {

        this.tag = tag;
    }

    @Override
    public List<Contact> filter(
            List<Contact> contacts) {

        return contacts.stream()

                .filter(contact ->
                        contact.getTags()
                                .contains(tag))

                .collect(Collectors.toList());

    }

}