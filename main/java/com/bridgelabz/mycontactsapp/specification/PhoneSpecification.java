package com.bridgelabz.mycontactsapp.specification;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.PhoneNumber;

/**
 * Search using phone number.
 */
public class PhoneSpecification
        implements ContactSpecification {

    private String phone;

    public PhoneSpecification(String phone) {

        this.phone = phone;
    }

    @Override
    public boolean isSatisfiedBy(Contact contact) {

        return contact.getPhoneNumbers()
                .stream()
                .map(PhoneNumber::getNumber)
                .anyMatch(number ->
                        number.contains(phone));

    }

}