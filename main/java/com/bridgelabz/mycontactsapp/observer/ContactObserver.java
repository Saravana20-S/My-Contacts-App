package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Observer interface.
 *
 * Any class interested in contact deletion
 * events implements this interface.
 */
public interface ContactObserver {

    /**
     * Called whenever a contact is deleted.
     *
     * @param contact Deleted contact
     * @param deleteType SOFT or HARD
     */
    void update(Contact contact, String deleteType);

}