package com.bridgelabz.mycontactsapp.decorator;


/**
 * Concrete Decorator.
 *
 * Converts contact details
 * into uppercase format.
 */
public class UpperCaseDecorator
        extends ContactViewDecorator {



    public UpperCaseDecorator(
            ContactView contactView){

        super(contactView);
    }



    @Override
    public String display(){


        return super.display()
                .toUpperCase();

    }

}