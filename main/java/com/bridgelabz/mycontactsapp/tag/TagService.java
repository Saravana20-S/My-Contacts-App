package com.bridgelabz.mycontactsapp.tag;

import com.bridgelabz.mycontactsapp.model.Contact;

/**
 * Handles Tag Operations.
 */
public class TagService {

    private TagRepository repository;

    /**
     * Constructor
     */
    public TagService(
            TagRepository repository) {

        this.repository = repository;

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

            Tag tag) {

        contact.getTags().add(tag);

    }

}