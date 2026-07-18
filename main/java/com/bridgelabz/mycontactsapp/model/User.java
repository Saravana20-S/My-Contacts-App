package com.bridgelabz.mycontactsapp.model;

/**
 * User is the parent class for all user types.
 * This class demonstrates Encapsulation by keeping
 * all fields private.
 */
public class User {

    // User full name
    private String name;

    // User email
    private String email;

    // Hashed password
    private String password;

    // User type (FREE / PREMIUM)
    private String userType;

    /**
     * Default Constructor
     */
    public User() {
    }

    /**
     * Parameterized Constructor
     */
    public User(String name, String email, String password, String userType) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.userType = userType;
    }

    // Getter Methods

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getUserType() {
        return userType;
    }

    // Setter Methods

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    /**
     * Display user information.
     * Password is intentionally hidden.
     */
    @Override
    public String toString() {
        return "User Details\n" +
                "----------------------\n" +
                "Name      : " + name + "\n" +
                "Email     : " + email + "\n" +
                "User Type : " + userType;
    }
}