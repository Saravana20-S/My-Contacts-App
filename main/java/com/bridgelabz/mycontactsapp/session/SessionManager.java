package com.bridgelabz.mycontactsapp.session;

import com.bridgelabz.mycontactsapp.model.User;

/**
 * Singleton Class
 *
 * Maintains the currently logged-in user.
 * Only one session can exist at a time.
 */
public class SessionManager {

    // Single instance of SessionManager
    private static SessionManager instance;

    // Currently logged-in user
    private User loggedInUser;

    /**
     * Private constructor prevents object creation
     * from outside the class.
     */
    private SessionManager() {
    }

    /**
     * Returns the single SessionManager instance.
     *
     * @return SessionManager
     */
    public static SessionManager getInstance() {

        if (instance == null) {
            instance = new SessionManager();
        }

        return instance;
    }

    /**
     * Store logged-in user.
     *
     * @param user Logged-in user
     */
    public void login(User user) {
        loggedInUser = user;
    }

    /**
     * Logout current user.
     */
    public void logout() {
        loggedInUser = null;
    }

    /**
     * Returns logged-in user.
     *
     * @return User
     */
    public User getLoggedInUser() {
        return loggedInUser;
    }

    /**
     * Checks whether any user is logged in.
     *
     * @return true if user exists
     */
    public boolean isLoggedIn() {
        return loggedInUser != null;
    }
}