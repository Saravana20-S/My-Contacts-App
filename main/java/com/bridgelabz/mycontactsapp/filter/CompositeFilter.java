package com.bridgelabz.mycontactsapp.filter;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite Pattern
 *
 * Combines multiple filter strategies.
 */
public class CompositeFilter implements FilterStrategy {

    // List of filter strategies
    private List<FilterStrategy> filters =
            new ArrayList<>();

    /**
     * Adds a new filter strategy.
     *
     * @param filter Filter Strategy
     */
    public void addFilter(FilterStrategy filter) {

        filters.add(filter);

    }

    /**
     * Applies all filters one after another.
     */
    @Override
    public List<Contact> filter(List<Contact> contacts) {

        List<Contact> result = contacts;

        for (FilterStrategy filter : filters) {

            result = filter.filter(result);

        }

        return result;

    }

}