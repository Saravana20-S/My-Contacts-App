package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject class.
 *
 * Maintains all observers and
 * notifies them whenever a
 * contact is deleted.
 */
public class ContactDeletionNotifier {

    // List of registered observers
    private final List<ContactObserver> observers;

    /**
     * Constructor
     */
    public ContactDeletionNotifier() {

        observers = new ArrayList<>();
    }

    /**
     * Registers a new observer.
     *
     * @param observer Observer object
     */
    public void addObserver(ContactObserver observer) {

        observers.add(observer);
    }

    /**
     * Removes an observer.
     *
     * @param observer Observer object
     */
    public void removeObserver(ContactObserver observer) {

        observers.remove(observer);
    }

    /**
     * Notify all observers.
     *
     * @param contact Deleted contact
     * @param deleteType SOFT/HARD
     */
    public void notifyObservers(Contact contact,
                                String deleteType) {

        for (ContactObserver observer : observers) {

            observer.update(contact, deleteType);
        }
    }

}