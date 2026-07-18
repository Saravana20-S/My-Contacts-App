package com.bridgelabz.mycontactsapp;

import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.model.User;
import com.bridgelabz.mycontactsapp.service.UserRegistrationService;

import java.util.Scanner;

/**
 * Entry point of MyContacts App.
 *
 * Demonstrates UC-01:
 * User Registration using
 * Builder Pattern + Factory Pattern.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserRegistrationService service =
                new UserRegistrationService();

        try {

            System.out.println("=================================");
            System.out.println("      MyContacts Registration");
            System.out.println("=================================");

            // Read user name
            System.out.print("Enter Name : ");
            String name = scanner.nextLine();

            // Read email
            System.out.print("Enter Email : ");
            String email = scanner.nextLine();

            // Read password
            System.out.print("Enter Password : ");
            String password = scanner.nextLine();

            // Read user type
            System.out.print("User Type (FREE/PREMIUM) : ");
            String userType = scanner.nextLine();

            // Register user
            User user = service.registerUser(
                    name,
                    email,
                    password,
                    userType);

            System.out.println("\nRegistration Successful!\n");
            System.out.println(user);

        } catch (InvalidUserException e) {

            System.out.println("\nRegistration Failed!");
            System.out.println(e.getMessage());

        } finally {

            scanner.close();
        }
    }
}