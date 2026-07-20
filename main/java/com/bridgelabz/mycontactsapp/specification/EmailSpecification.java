package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.EmailAddress;

/**
 * Search using Email.
 */
public class EmailSpecification
        implements ContactSpecification {

    private String email;

    public EmailSpecification(String email) {

        this.email = email;
    }

    @Override
    public boolean isSatisfiedBy(Contact contact) {

        return contact.getEmailAddresses()
                .stream()
                .map(EmailAddress::getEmail)
                .anyMatch(value ->
                        value.equalsIgnoreCase(email));

    }

}