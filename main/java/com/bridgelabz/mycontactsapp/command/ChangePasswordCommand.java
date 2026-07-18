package com.bridgelabz.mycontactsapp.command;

import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.util.PasswordUtil;
import com.bridgelabz.mycontactsapp.util.ValidationUtil;

/**
 * Concrete Command
 *
 * Changes the user's password.
 */
public class ChangePasswordCommand implements Command {

    private User user;

    private String newPassword;

    /**
     * Constructor
     *
     * @param user User object
     * @param newPassword New Password
     */
    public ChangePasswordCommand(User user,
                                 String newPassword) {

        this.user = user;
        this.newPassword = newPassword;
    }

    /**
     * Executes password change.
     */
    @Override
    public void execute() {

        try {

            // Validate password
            if (!ValidationUtil.isValidPassword(newPassword)) {

                throw new InvalidUserException(
                        "Password must contain at least "
                                + "8 characters, "
                                + "one uppercase, "
                                + "one lowercase and one digit.");
            }

            // Hash password before saving
            String hashedPassword =
                    PasswordUtil.hashPassword(newPassword);

            user.setPassword(hashedPassword);

            System.out.println("Password changed successfully.");

        } catch (InvalidUserException e) {

            System.out.println(e.getMessage());
        }
    }
}