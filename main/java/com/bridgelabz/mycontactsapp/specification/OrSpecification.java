package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Combines two specifications using OR.
 */
public class OrSpecification
        implements ContactSpecification {

    private ContactSpecification first;

    private ContactSpecification second;

    public OrSpecification(
            ContactSpecification first,
            ContactSpecification second) {

        this.first = first;
        this.second = second;
    }

    @Override
    public boolean isSatisfiedBy(Contact contact) {

        return first.isSatisfiedBy(contact)
                || second.isSatisfiedBy(contact);

    }

}