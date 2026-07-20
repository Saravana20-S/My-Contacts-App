package com.bridgelabz.mycontactsapp.search;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.specification.PhoneSpecification;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles Phone Search.
 */
public class PhoneSearchHandler extends SearchHandler {

    @Override
    public List<Contact> search(
            List<Contact> contacts,
            String keyword) {

        PhoneSpecification specification =
                new PhoneSpecification(keyword);

        List<Contact> result =
                contacts.stream()
                        .filter(specification::isSatisfiedBy)
                        .collect(Collectors.toList());

        if (!result.isEmpty()) {

            return result;
        }

        if (nextHandler != null) {

            return nextHandler.search(
                    contacts,
                    keyword);
        }

        return List.of();
    }

}