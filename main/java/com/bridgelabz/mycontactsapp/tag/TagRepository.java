package com.bridgelabz.mycontactsapp.tag;

import java.util.HashSet;
import java.util.Set;

/**
 * Stores all available tags.
 */
public class TagRepository {

    private Set<Tag> tags =
            new HashSet<>();

    /**
     * Add tag.
     */
    public void addTag(Tag tag) {

        tags.add(tag);

    }

    /**
     * Get all tags.
     */
    public Set<Tag> getTags() {

        return tags;

    }

}