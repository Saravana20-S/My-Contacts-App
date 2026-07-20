package com.bridgelabz.mycontactsapp.service;

import com.bridgelabz.mycontactsapp.composite.ContactGroup;
import com.bridgelabz.mycontactsapp.composite.ContactLeaf;
import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;

import java.util.List;

/**
 * Handles all bulk operations.
 *
 * Uses:
 * - Composite Pattern
 * - Streams API
 * - Lambda Expressions
 * - Method References
 */
public class BulkOperationService {

    private ContactRepository repository;

    /**
     * Constructor
     *
     * @param repository Contact Repository
     */
    public BulkOperationService(ContactRepository repository) {

        this.repository = repository;
    }

    /**
     * Creates a Contact Group from
     * selected contacts.
     *
     * @param groupName Group Name
     * @param contacts Selected Contacts
     * @return ContactGroup
     */
    public ContactGroup createGroup(
            String groupName,
            List<Contact> contacts) {

        ContactGroup group =
                new ContactGroup(groupName);

        contacts.stream()
                .map(ContactLeaf::new)
                .forEach(group::add);

        return group;
    }

    /**
     * Bulk Delete
     *
     * @param group Contact Group
     */
    public void bulkDelete(ContactGroup group) {

        System.out.println("\nBulk Delete Started");

        group.delete();

        System.out.println("Bulk Delete Completed");
    }

    /**
     * Bulk Tag
     *
     * @param group Contact Group
     * @param tag Tag Name
     */
    public void bulkTag(
            ContactGroup group,
            String tag) {

        System.out.println("\nAdding Tag : " + tag);

        group.addTag(tag);

        System.out.println("Tag Added Successfully");
    }

    /**
     * Bulk Export
     *
     * @param group Contact Group
     */
    public void bulkExport(ContactGroup group) {

        System.out.println("\nExporting Contacts");

        group.export();

        System.out.println("Export Completed");
    }

}