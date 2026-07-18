package com.bridgelabz.mycontactsapp.decorator;


/**
 * Abstract Decorator.
 *
 * Maintains reference to another
 * ContactView object.
 */
public abstract class ContactViewDecorator
        implements ContactView {


    protected ContactView contactView;



    public ContactViewDecorator(
            ContactView contactView){

        this.contactView = contactView;
    }



    @Override
    public String display(){

        return contactView.display();
    }

}