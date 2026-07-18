package com.bridgelabz.mycontactsapp.decorator;


import com.bridgelabz.mycontactsapp.model.Contact;
import com.bridgelabz.mycontactsapp.model.EmailAddress;



/**
 * Concrete Decorator.
 *
 * Masks email information
 * for privacy.
 */
public class MaskedEmailDecorator
        extends ContactViewDecorator {


    public MaskedEmailDecorator(
            ContactView contactView){

        super(contactView);
    }



    @Override
    public String display(){


        String result =
                super.display();



        for(EmailAddress email :
                getContact().getEmailAddresses()){


            String original =
                    email.getEmail();


            String masked =
                    maskEmail(original);



            result =
                    result.replace(
                            original,
                            masked);
        }


        return result;

    }



    /**
     * Masks email.
     *
     * Example:
     *
     * sarav@gmail.com
     *
     * becomes
     *
     * s*****@gmail.com
     */
    private String maskEmail(String email){


        String[] parts =
                email.split("@");


        if(parts.length != 2){

            return email;
        }


        String name =
                parts[0];


        return name.charAt(0)
                +"*****@"
                +parts[1];

    }



    /**
     * Gets Contact object from decorator chain.
     */
    private Contact getContact(){

        if(contactView instanceof BasicContactView){

            return ((BasicContactView)
                    contactView)
                    .contact;
        }


        return null;
    }

}