package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Search by Contact Name.
 */
public class NameSpecification
        implements ContactSpecification {

    private String keyword;

    /**
     * Constructor
     *
     * @param keyword Search keyword
     */
    public NameSpecification(String keyword) {

        this.keyword = keyword;
    }

    /**
     * Performs case-insensitive search.
     */
    @Override
    public boolean isSatisfiedBy(Contact contact) {

        return contact.getName()
                .toLowerCase()
                .contains(keyword.toLowerCase());

    }

}