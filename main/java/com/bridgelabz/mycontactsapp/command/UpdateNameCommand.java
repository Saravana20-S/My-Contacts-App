package com.bridgelabz.mycontactsapp.command;

import com.bridgelabz.mycontactsapp.model.User;

/**
 * Concrete Command
 *
 * Updates the user's name.
 */
public class UpdateNameCommand implements Command {

    // Receiver object
    private User user;

    // New name to be updated
    private String newName;

    /**
     * Constructor
     *
     * @param user User object
     * @param newName Updated name
     */
    public UpdateNameCommand(User user, String newName) {
        this.user = user;
        this.newName = newName;
    }

    /**
     * Executes the name update.
     */
    @Override
    public void execute() {

        user.setName(newName);

        System.out.println("Name updated successfully.");
    }
}