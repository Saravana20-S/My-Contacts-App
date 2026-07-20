package com.bridgelabz.mycontactsapp.tag;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory
 *
 * Shares Tag objects.
 */
public class TagFactory {

    // Shared objects
    private static final Map<String, Tag> tagPool =
            new HashMap<>();

    /**
     * Returns shared Tag instance.
     *
     * @param tagName Tag Name
     * @return Shared Tag
     */
    public static Tag getTag(String tagName) {

        String key =
                tagName.toUpperCase();

        if (!tagPool.containsKey(key)) {

            tagPool.put(
                    key,
                    new Tag(key));

        }

        return tagPool.get(key);

    }

}