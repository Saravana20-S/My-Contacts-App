package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.tag.Tag;

/**
 * Observer Interface.
 */
public interface TagObserver {

    /**
     * Called whenever a tag
     * is assigned.
     *
     * @param contact Contact
     * @param tag Tag
     */
    void update(Contact contact,
                Tag tag);

}