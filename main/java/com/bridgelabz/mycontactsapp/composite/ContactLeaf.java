package com.bridgelabz.mycontactsapp.composite;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Leaf Class
 *
 * Represents a single contact.
 */
public class ContactLeaf implements ContactComponent {

    private Contact contact;

    /**
     * Constructor
     *
     * @param contact Contact object
     */
    public ContactLeaf(Contact contact) {

        this.contact = contact;
    }

    /**
     * Display contact.
     */
    @Override
    public void display() {

        System.out.println(contact);
    }

    /**
     * Delete single contact.
     */
    @Override
    public void delete() {

        contact.setDeleted(true);

        System.out.println(
                contact.getName()
                        + " deleted.");
    }

    /**
     * Add tag.
     */
    @Override
    public void addTag(String tag) {

        contact.setNotes(
                contact.getNotes()
                        + " #" + tag);

        System.out.println(
                "Tag added to "
                        + contact.getName());

    }

    /**
     * Export contact.
     */
    @Override
    public void export() {

        System.out.println(
                "Exported : "
                        + contact.getName());

    }

}