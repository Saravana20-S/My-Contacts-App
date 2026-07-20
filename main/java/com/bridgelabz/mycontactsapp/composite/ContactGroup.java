package com.bridgelabz.mycontactsapp.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite Class
 *
 * Represents multiple contacts.
 */
public class ContactGroup implements ContactComponent {

    private String groupName;

    private List<ContactComponent> contacts;

    /**
     * Constructor
     *
     * @param groupName Group Name
     */
    public ContactGroup(String groupName) {

        this.groupName = groupName;

        contacts = new ArrayList<>();
    }

    /**
     * Add contact.
     *
     * @param component Contact Component
     */
    public void add(ContactComponent component) {

        contacts.add(component);
    }

    /**
     * Remove contact.
     *
     * @param component Contact Component
     */
    public void remove(ContactComponent component) {

        contacts.remove(component);
    }

    /**
     * Display all contacts.
     */
    @Override
    public void display() {

        System.out.println(
                "\nGroup : "
                        + groupName);

        contacts.forEach(ContactComponent::display);

    }

    /**
     * Bulk Delete.
     */
    @Override
    public void delete() {

        contacts.forEach(ContactComponent::delete);

    }

    /**
     * Bulk Tag.
     */
    @Override
    public void addTag(String tag) {

        contacts.forEach(
                contact ->
                        contact.addTag(tag));

    }

    /**
     * Bulk Export.
     */
    @Override
    public void export() {

        contacts.forEach(ContactComponent::export);

    }

}