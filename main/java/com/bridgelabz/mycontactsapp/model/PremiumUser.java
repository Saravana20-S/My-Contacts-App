package com.bridgelabz.mycontactsapp.model;

/**
 * Represents a Premium User.
 * Inherits all properties from User.
 */
public class PremiumUser extends User {

    /**
     * Default Constructor
     */
    public PremiumUser() {
        super();
    }

    /**
     * Parameterized Constructor
     */
    public PremiumUser(String name, String email,
                       String password, String userType) {

        super(name, email, password, userType);
    }

    /**
     * Display Premium User information.
     */
    @Override
    public String toString() {
        return super.toString() + "\nMembership : PREMIUM";
    }
}