package com.bridgelabz.mycontactsapp;

import com.bridgelabz.mycontactsapp.auth.AuthenticationContext;
import com.bridgelabz.mycontactsapp.auth.BasicAuthentication;
import com.bridgelabz.mycontactsapp.command.*;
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
                System.out.println(sessionManager.getLoggedInUser());

// --------------------------------------------
// UC3 : USER PROFILE MANAGEMENT
// --------------------------------------------

                boolean exit = false;

                while (!exit) {

                    System.out.println("\n========= PROFILE MENU =========");
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Email");
                    System.out.println("3. Change Password");
                    System.out.println("4. Update Preferences");
                    System.out.println("5. View Profile");
                    System.out.println("6. Logout");
                    System.out.print("Enter your choice : ");

                    int choice = Integer.parseInt(scanner.nextLine());

                    ProfileCommandInvoker invoker =
                            new ProfileCommandInvoker();

                    switch (choice) {

                        case 1:

                            System.out.print("Enter New Name : ");
                            String newName = scanner.nextLine();

                            Command updateName =
                                    new UpdateNameCommand(
                                            sessionManager.getLoggedInUser(),
                                            newName);

                            invoker.executeCommand(updateName);

                            break;

                        case 2:

                            System.out.print("Enter New Email : ");
                            String newEmail = scanner.nextLine();

                            Command updateEmail =
                                    new UpdateEmailCommand(
                                            sessionManager.getLoggedInUser(),
                                            newEmail);

                            invoker.executeCommand(updateEmail);

                            break;

                        case 3:

                            System.out.print("Enter New Password : ");
                            String newPassword = scanner.nextLine();

                            Command changePassword =
                                    new ChangePasswordCommand(
                                            sessionManager.getLoggedInUser(),
                                            newPassword);

                            invoker.executeCommand(changePassword);

                            break;

                        case 4:

                            System.out.print("Enter Theme (Light/Dark): ");
                            String theme = scanner.nextLine();

                            System.out.print("Enable Notifications (true/false): ");
                            boolean notifications =
                                    Boolean.parseBoolean(scanner.nextLine());

                            Command preferences =
                                    new UpdatePreferencesCommand(
                                            sessionManager.getLoggedInUser(),
                                            theme,
                                            notifications);

                            invoker.executeCommand(preferences);

                            break;

                        case 5:

                            System.out.println("\n===== USER PROFILE =====");
                            System.out.println(sessionManager.getLoggedInUser());

                            break;

                        case 6:

                            sessionManager.logout();

                            System.out.println("\nLogged out successfully.");

                            exit = true;

                            break;

                        default:

                            System.out.println("Invalid Choice.");
                    }
                }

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