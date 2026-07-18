package com.bridgelabz.mycontactsapp.command;

import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.util.ValidationUtil;

/**
 * Concrete Command
 *
 * Updates the user's email.
 */
public class UpdateEmailCommand implements Command {

    private User user;
    private String newEmail;

    /**
     * Constructor
     *
     * @param user User object
     * @param newEmail Updated email
     */
    public UpdateEmailCommand(User user, String newEmail) {

        this.user = user;
        this.newEmail = newEmail;
    }

    /**
     * Executes the email update.
     */
    @Override
    public void execute() {

        try {

            // Validate email
            if (!ValidationUtil.isValidEmail(newEmail)) {

                throw new InvalidUserException("Invalid Email Address.");
            }

            user.setEmail(newEmail);

            System.out.println("Email updated successfully.");

        } catch (InvalidUserException e) {

            System.out.println(e.getMessage());
        }
    }
}