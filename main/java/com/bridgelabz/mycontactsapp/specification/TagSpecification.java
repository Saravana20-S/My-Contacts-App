package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Search using Tag.
 */
public class TagSpecification
        implements ContactSpecification {

    private String tag;

    public TagSpecification(String tag) {

        this.tag = tag;
    }

    @Override
    public boolean isSatisfiedBy(Contact contact) {

        return contact.getTags()
                .stream()
                .anyMatch(value ->
                        value.equalsIgnoreCase(tag));

    }

}