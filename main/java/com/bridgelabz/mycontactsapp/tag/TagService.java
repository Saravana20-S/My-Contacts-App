package com.bridgelabz.mycontactsapp.tag;

import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.observer.TagNotificationService;

/**
 * Handles Tag Operations.
 */
public class TagService {

    private TagRepository repository;

    private TagNotificationService notificationService;

    /**
     * Constructor
     */
    public TagService(
            TagRepository repository) {

        this.repository = repository;

    }

    public TagService(
            TagRepository repository,
            TagNotificationService notificationService) {

        this.repository = repository;
        this.notificationService = notificationService;

    }

    /**
     * Creates a custom tag.
     */
    public Tag createTag(
            String name) {

        Tag tag =
                TagFactory.getTag(name);

        repository.addTag(tag);

        return tag;

    }

    /**
     * Assign tag to contact.
     */
    public void assignTag(

            Contact contact,

            Tag tag){

        contact.getTags().add(tag);

        notificationService.notifyObservers(
                contact,
                tag);

    }

}