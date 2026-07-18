package com.bridgelabz.mycontactsapp.builder;

import com.bridgelabz.mycontactsapp.model.FreeUser;
import com.bridgelabz.mycontactsapp.model.PremiumUser;
import com.bridgelabz.mycontactsapp.model.User;

/**
 * Builder Pattern
 *
 * This class helps create a User object step-by-step.
 * It avoids constructors with many parameters and
 * makes object creation more readable.
 */
public class UserBuilder {

    // User object being built
    private User user;
    private String name;
    private String email;
    private String password;
    private String userType;

    /**
     * Constructor initializes an empty User object.
     */
    public UserBuilder() {
        user = new User();
    }

    /**
     * Set user's name.
     *
     * @param name User name
     * @return Current Builder object
     */
    public UserBuilder setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Set user's email.
     *
     * @param email User email
     * @return Current Builder object
     */
    public UserBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    /**
     * Set user's password.
     *
     * Password should already be hashed before
     * calling this method.
     *
     * @param password Hashed password
     * @return Current Builder object
     */
    public UserBuilder setPassword(String password) {
        this.password = password;
        return this;
    }

    /**
     * Set user type.
     *
     * @param userType FREE or PREMIUM
     * @return Current Builder object
     */
    public UserBuilder setUserType(String userType) {
        this.userType = userType;
        return this;
    }

    /**
     * Return the completed User object.
     *
     * @return User
     */
    public User build() {


        if(userType.equalsIgnoreCase("FREE")) {
            return new FreeUser(name, email, password, userType);
        }

        return new PremiumUser(name, email, password, userType);
    }
}