package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.tag.Tag;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject
 *
 * Observer Pattern
 */
public class TagNotificationService {

    private List<TagObserver> observers =
            new ArrayList<>();

    /**
     * Register Observer.
     */
    public void addObserver(
            TagObserver observer){

        observers.add(observer);

    }

    /**
     * Notify Observers.
     */
    public void notifyObservers(

            Contact contact,

            Tag tag){

        for(TagObserver observer : observers){

            observer.update(contact, tag);

        }

    }

}