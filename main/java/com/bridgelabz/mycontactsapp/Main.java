package com.bridgelabz.mycontactsapp;

import com.bridgelabz.mycontactsapp.auth.AuthenticationContext;
import com.bridgelabz.mycontactsapp.auth.BasicAuthentication;
import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.repository.UserRepository;
import com.bridgelabz.mycontactsapp.service.UserRegistrationService;
import com.bridgelabz.mycontactsapp.session.SessionManager;

import java.util.Optional;
import java.util.Scanner;

/**
 * Main class of MyContacts Application.
 *
 * UC1 : User Registration
 * UC2 : User Authentication
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserRegistrationService registrationService =
                new UserRegistrationService();

        // Repository to store all users
        UserRepository repository = new UserRepository();

        // Singleton Session Manager
        SessionManager sessionManager =
                SessionManager.getInstance();

        try {

            System.out.println("====================================");
            System.out.println("     MY CONTACTS APPLICATION");
            System.out.println("====================================");

            // -----------------------------
            // USER REGISTRATION
            // -----------------------------

            System.out.println("\nUSER REGISTRATION");

            System.out.print("Enter Name : ");
            String name = scanner.nextLine();

            System.out.print("Enter Email : ");
            String email = scanner.nextLine();

            System.out.print("Enter Password : ");
            String password = scanner.nextLine();

            System.out.print("User Type (FREE/PREMIUM) : ");
            String userType = scanner.nextLine();

            // Register User
            User user = registrationService.registerUser(
                    name,
                    email,
                    password,
                    userType);

            // Save user in repository
            repository.addUser(user);

            System.out.println("\nRegistration Successful.");

            // -----------------------------
            // USER LOGIN
            // -----------------------------

            System.out.println("\nLOGIN");

            System.out.print("Enter Email : ");
            String loginEmail = scanner.nextLine();

            System.out.print("Enter Password : ");
            String loginPassword = scanner.nextLine();

            // Strategy Pattern
            AuthenticationContext context =
                    new AuthenticationContext(
                            new BasicAuthentication());

            // Authenticate user
            Optional<User> loggedInUser =
                    context.authenticate(
                            loginEmail,
                            loginPassword,
                            repository);

            if (loggedInUser.isPresent()) {

                // Singleton Pattern
                sessionManager.login(loggedInUser.get());

                System.out.println("\nLogin Successful!");

                System.out.println(
                        "Welcome "
                                + sessionManager
                                .getLoggedInUser()
                                .getName());

                System.out.println("\nLogged In User");

                System.out.println(
                        sessionManager.getLoggedInUser());

            } else {

                System.out.println(
                        "\nInvalid Email or Password.");

            }

        } catch (InvalidUserException e) {

            System.out.println(e.getMessage());

        } finally {

            scanner.close();
        }
    }
}