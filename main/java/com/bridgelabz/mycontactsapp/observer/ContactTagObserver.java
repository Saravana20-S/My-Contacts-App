package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.tag.Tag;

/**
 * Concrete Observer.
 */
public class ContactTagObserver
        implements TagObserver {

    @Override
    public void update(
            Contact contact,
            Tag tag) {

        System.out.println(

                "\n[Notification] "

                        + tag.getName()

                        + " assigned to "

                        + contact.getName());

    }

}