package com.bridgelabz.mycontactsapp.repository;

import com.bridgelabz.mycontactsapp.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository class used to store registered users.
 *
 * Currently, users are stored in memory using an ArrayList.
 * In future, this can be replaced with a database or file.
 */
public class UserRepository {

    // List to store all registered users
    private final List<User> users;

    /**
     * Constructor initializes the user list.
     */
    public UserRepository() {
        users = new ArrayList<>();
    }

    /**
     * Adds a new user to the repository.
     *
     * @param user Registered user
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Find a user by email.
     *
     * @param email User email
     * @return Optional<User>
     */
    public Optional<User> findByEmail(String email) {

        for (User user : users) {

            if (user.getEmail().equalsIgnoreCase(email)) {
                return Optional.of(user);
            }
        }

        return Optional.empty();
    }

    /**
     * Display all registered users.
     * (Useful for testing.)
     */
    public void displayUsers() {

        for (User user : users) {
            System.out.println(user);
            System.out.println("--------------------------");
        }
    }
}