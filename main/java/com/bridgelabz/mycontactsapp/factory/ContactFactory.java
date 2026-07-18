package com.bridgelabz.mycontactsapp.factory;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.OrganizationContact;
import com.bridgelabz.mycontactsapp.model.PersonContact;

/**
 * Factory class responsible for creating
 * different types of Contact objects.
 */
public class ContactFactory {

    /**
     * Creates a Contact object based on type.
     *
     * @param contactType PERSON or ORGANIZATION
     * @return Contact object
     */
    public static Contact createContact(String contactType) {

        if (contactType.equalsIgnoreCase("PERSON")) {
            return new PersonContact();
        }

        if (contactType.equalsIgnoreCase("ORGANIZATION")) {
            return new OrganizationContact();
        }

        throw new IllegalArgumentException("Invalid Contact Type.");
    }
}