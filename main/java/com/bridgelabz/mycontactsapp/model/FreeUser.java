package com.bridgelabz.mycontactsapp.model;

/**
 * Represents a Free User.
 * Inherits all properties from User.
 */
public class FreeUser extends User {

    /**
     * Default Constructor
     */
    public FreeUser() {
        super();
    }

    /**
     * Parameterized Constructor
     */
    public FreeUser(String name, String email,
                    String password, String userType) {

        super(name, email, password, userType);
    }

    /**
     * Display Free User information.
     */
    @Override
    public String toString() {
        return super.toString() + "\nMembership : FREE";
    }
}