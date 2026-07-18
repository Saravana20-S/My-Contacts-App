package com.bridgelabz.mycontactsapp.observer;

import com.bridgelabz.mycontactsapp.model.Contact;

import java.time.LocalDateTime;

/**
 * Concrete Observer.
 *
 * Logs deletion details.
 */
public class AuditLogger implements ContactObserver {

    /**
     * Called automatically when a contact
     * is deleted.
     */
    @Override
    public void update(Contact contact,
                       String deleteType) {

        System.out.println("\n========== AUDIT LOG ==========");

        System.out.println(
                "Contact Name : "
                        + contact.getName());

        System.out.println(
                "Delete Type  : "
                        + deleteType);

        System.out.println(
                "Deleted At   : "
                        + LocalDateTime.now());

        System.out.println("===============================");
    }
}