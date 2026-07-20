package com.bridgelabz.mycontactsapp.tag;

import java.util.Objects;

/**
 * Represents a Tag.
 *
 * Flyweight Object
 */
public class Tag {

    // Tag name
    private String name;

    /**
     * Constructor
     *
     * @param name Tag Name
     */
    public Tag(String name) {

        this.name = name.toUpperCase();

    }

    /**
     * Returns tag name.
     */
    public String getName() {

        return name;

    }

    /**
     * Two tags are equal if their names are equal.
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Tag))
            return false;

        Tag tag = (Tag) obj;

        return name.equals(tag.name);

    }

    /**
     * HashCode for HashSet.
     */
    @Override
    public int hashCode() {

        return Objects.hash(name);

    }

    @Override
    public String toString() {

        return name;

    }

}