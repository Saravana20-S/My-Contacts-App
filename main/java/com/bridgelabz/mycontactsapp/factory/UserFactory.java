package com.bridgelabz.mycontactsapp.factory;

import com.bridgelabz.mycontactsapp.model.FreeUser;
import com.bridgelabz.mycontactsapp.model.PremiumUser;
import com.bridgelabz.mycontactsapp.model.User;

/**
 * Factory Pattern
 *
 * Creates different types of User objects
 * without exposing the object creation logic
 * to the client.
 */
public class UserFactory {

    /**
     * Creates a User object based on the user type.
     *
     * @param userType FREE or PREMIUM
     * @param name User name
     * @param email User email
     * @param password Hashed password
     * @return User object
     */
    public static User createUser(String userType,
                                  String name,
                                  String email,
                                  String password) {

        if (userType.equalsIgnoreCase("FREE")) {

            return new FreeUser(name, email, password, "FREE");

        } else if (userType.equalsIgnoreCase("PREMIUM")) {

            return new PremiumUser(name, email, password, "PREMIUM");

        }

        return null;
    }
}