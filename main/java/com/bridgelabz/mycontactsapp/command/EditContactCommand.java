package com.bridgelabz.mycontactsapp.command;


import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.memento.ContactCaretaker;
import com.bridgelabz.mycontactsapp.memento.ContactMemento;


/**
 * Concrete Command.
 *
 * Handles contact editing.
 */
public class EditContactCommand
        implements Command {



    private Contact contact;


    private String newName;


    private ContactCaretaker caretaker;




    public EditContactCommand(
            Contact contact,
            String newName,
            ContactCaretaker caretaker){


        this.contact = contact;

        this.newName = newName;

        this.caretaker = caretaker;

    }





    @Override
    public void execute(){



        // Save old state before modification

        caretaker.saveState(
                new ContactMemento(
                        new Contact(contact)));



        // Update contact

        contact.setName(newName);



        System.out.println(
                "Contact updated successfully");

    }


}