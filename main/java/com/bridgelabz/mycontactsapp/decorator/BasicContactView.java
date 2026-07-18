package com.bridgelabz.mycontactsapp.decorator;

import com.bridgelabz.mycontactsapp.model.Contact;


/**
 * Concrete Component.
 *
 * Provides basic contact display.
 */
public class BasicContactView implements ContactView {


    protected Contact contact;


    /**
     * Constructor
     *
     * @param contact Contact object
     */
    public BasicContactView(Contact contact){

        this.contact = contact;
    }



    @Override
    public String display(){

        return contact.toString();
    }

}