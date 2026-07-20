package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Specification Interface
 *
 * Defines the search criteria.
 * Every specification must implement this interface.
 */
public interface ContactSpecification {

    /**
     * Checks whether a contact satisfies
     * the given condition.
     *
     * @param contact Contact object
     * @return true if matched
     */
    boolean isSatisfiedBy(Contact contact);

}