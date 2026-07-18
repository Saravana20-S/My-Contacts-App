package com.bridgelabz.mycontactsapp.memento;

import com.bridgelabz.mycontactsapp.model.Contact;


/**
 * Memento Object.
 *
 * Stores previous state of Contact.
 *
 * Used for Undo operation.
 */
public class ContactMemento {


    private final Contact state;


    /**
     * Constructor
     *
     * @param state Contact previous state
     */
    public ContactMemento(Contact state){

        this.state = state;
    }



    /**
     * Returns saved state.
     *
     * @return Contact state
     */
    public Contact getState(){

        return state;
    }

}