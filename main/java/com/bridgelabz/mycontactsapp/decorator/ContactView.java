package com.bridgelabz.mycontactsapp.decorator;


/**
 * Component Interface of Decorator Pattern.
 *
 * Every contact display class
 * implements this interface.
 */
public interface ContactView {


    /**
     * Returns formatted contact details.
     *
     * @return contact details string
     */
    String display();

}