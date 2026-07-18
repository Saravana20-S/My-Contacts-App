package com.bridgelabz.mycontactsapp.memento;


import java.util.Stack;


/**
 * Caretaker
 *
 * Stores contact history.
 *
 * Responsible for Undo.
 */
public class ContactCaretaker {



    private Stack<ContactMemento> history;



    public ContactCaretaker(){

        history = new Stack<>();
    }




    /**
     * Save current state.
     */
    public void saveState(
            ContactMemento memento){

        history.push(memento);
    }




    /**
     * Restore previous state.
     */
    public ContactMemento undo(){


        if(!history.isEmpty()){

            return history.pop();
        }


        return null;

    }

}