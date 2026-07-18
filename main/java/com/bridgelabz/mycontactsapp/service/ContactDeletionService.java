package com.bridgelabz.mycontactsapp.service;

import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.observer.AuditLogger;
import com.bridgelabz.mycontactsapp.observer.ContactDeletionNotifier;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * Service class responsible for deleting contacts.
 *
 * Supports:
 * 1. Soft Delete
 * 2. Hard Delete
 * 3. Observer Notification
 */
public class ContactDeletionService {

    // Repository object
    private final ContactRepository repository;

    // Subject (Observer Pattern)
    private final ContactDeletionNotifier notifier;

    /**
     * Constructor
     *
     * @param repository Contact Repository
     */
    public ContactDeletionService(ContactRepository repository) {

        this.repository = repository;

        // Create notifier
        notifier = new ContactDeletionNotifier();

        // Register Audit Logger
        notifier.addObserver(new AuditLogger());
    }

    /**
     * Performs Soft Delete.
     *
     * Contact is marked as deleted
     * but still exists in repository.
     *
     * @param id Contact UUID
     */
    public void softDelete(UUID id)
            throws InvalidUserException {

        // Find contact
        Optional<Contact> optional =
                repository.findById(id);

        // Contact not found
        if (optional.isEmpty()) {

            throw new InvalidUserException(
                    "Contact not found.");
        }

        Contact contact = optional.get();

        // Already deleted
        if (contact.isDeleted()) {

            throw new InvalidUserException(
                    "Contact already deleted.");
        }

        // Soft Delete
        repository.softDelete(id);

        // Notify observers
        notifier.notifyObservers(
                contact,
                "SOFT DELETE");

        System.out.println(
                "\nContact Soft Deleted Successfully.");
    }

    /**
     * Performs Hard Delete.
     *
     * Removes contact permanently.
     *
     * @param id Contact UUID
     */
    public void hardDelete(UUID id)
            throws InvalidUserException {

        Optional<Contact> optional =
                repository.findById(id);

        if (optional.isEmpty()) {

            throw new InvalidUserException(
                    "Contact not found.");
        }

        Contact contact = optional.get();

        // Hard delete from repository
        repository.hardDelete(id);

        // Notify observers
        notifier.notifyObservers(
                contact,
                "HARD DELETE");

        System.out.println(
                "\nContact Permanently Deleted.");
    }

}