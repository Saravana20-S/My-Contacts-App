package com.bridgelabz.mycontactsapp.composite;

/**
 * Component Interface
 *
 * Common interface for both
 * single contact and group.
 */
public interface ContactComponent {

    /**
     * Displays contact information.
     */
    void display();

    /**
     * Performs bulk delete.
     */
    void delete();

    /**
     * Adds tag.
     *
     * @param tag Contact tag
     */
    void addTag(String tag);

    /**
     * Export contact.
     */
    void export();

}