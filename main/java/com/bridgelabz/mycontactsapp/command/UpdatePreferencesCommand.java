package com.bridgelabz.mycontactsapp.command;

import com.bridgelabz.mycontactsapp.model.User;

/**
 * Concrete Command
 *
 * Updates user preferences.
 */
public class UpdatePreferencesCommand implements Command {

    private User user;

    private String theme;

    private boolean notificationsEnabled;

    /**
     * Constructor
     *
     * @param user User object
     * @param theme Theme
     * @param notificationsEnabled Notification status
     */
    public UpdatePreferencesCommand(User user,
                                    String theme,
                                    boolean notificationsEnabled) {

        this.user = user;
        this.theme = theme;
        this.notificationsEnabled = notificationsEnabled;
    }

    /**
     * Executes preference update.
     */
    @Override
    public void execute() {

        user.setTheme(theme);

        user.setNotificationsEnabled(
                notificationsEnabled);

        System.out.println(
                "Preferences updated successfully.");
    }
}