package com.bridgelabz.mycontactsapp.model;

import com.bridgelabz.mycontactsapp.tag.Tag;

/**
 * Association class between
 * Contact and Tag.
 *
 * Represents one tag assigned
 * to one contact.
 */
public class ContactTag {

    // Contact
    private Contact contact;

    // Tag
    private Tag tag;

    /**
     * Constructor
     *
     * @param contact Contact
     * @param tag Tag
     */
    public ContactTag(Contact contact,
                      Tag tag) {

        this.contact = contact;
        this.tag = tag;

    }

    /**
     * Returns Contact.
     */
    public Contact getContact() {
        return contact;
    }

    /**
     * Returns Tag.
     */
    public Tag getTag() {
        return tag;
    }

    @Override
    public String toString() {

        return contact.getName()
                + " -> "
                + tag.getName();

    }

}