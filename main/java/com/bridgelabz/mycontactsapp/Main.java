package com.bridgelabz.mycontactsapp;


import com.bridgelabz.mycontactsapp.auth.AuthenticationContext;
import com.bridgelabz.mycontactsapp.auth.BasicAuthentication;
import com.bridgelabz.mycontactsapp.command.*;
import com.bridgelabz.mycontactsapp.exception.InvalidUserException;
import com.bridgelabz.mycontactsapp.memento.ContactCaretaker;
import com.bridgelabz.mycontactsapp.memento.ContactMemento;
import com.bridgelabz.mycontactsapp.model.*;
import com.bridgelabz.mycontactsapp.repository.ContactRepository;
import com.bridgelabz.mycontactsapp.repository.UserRepository;
import com.bridgelabz.mycontactsapp.service.ContactDeletionService;
import com.bridgelabz.mycontactsapp.service.ContactService;
import com.bridgelabz.mycontactsapp.service.UserRegistrationService;
import com.bridgelabz.mycontactsapp.session.SessionManager;
import com.bridgelabz.mycontactsapp.decorator.*;
import java.util.UUID;

import java.util.Optional;
import java.util.Scanner;


/**
 * Main class of MyContacts Application.
 *
 * UC1 : User Registration
 * UC2 : User Authentication
 * UC3 : User Profile Management
 * UC4 : Create Contact
 */
public class Main {


    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        UserRegistrationService registrationService =
                new UserRegistrationService();


        UserRepository userRepository =
                new UserRepository();


        ContactRepository contactRepository =
                new ContactRepository();


        ContactService contactService =
                new ContactService(contactRepository);

        ContactDeletionService deletionService =
                new ContactDeletionService(contactRepository);

        // UC6 Memento Pattern
        // Stores previous contact states for Undo operation
        ContactCaretaker caretaker =
                new ContactCaretaker();


        // UC6 Command Pattern
        // Stores executed commands for Redo operation
        CommandHistory commandHistory =
                new CommandHistory();


        SessionManager sessionManager =
                SessionManager.getInstance();



        try {


            System.out.println("====================================");
            System.out.println("     MY CONTACTS APPLICATION");
            System.out.println("====================================");



            // =============================
            // UC1 USER REGISTRATION
            // =============================


            System.out.println("\nUSER REGISTRATION");


            System.out.print("Enter Name : ");
            String name = scanner.nextLine();


            System.out.print("Enter Email : ");
            String email = scanner.nextLine();


            System.out.print("Enter Password : ");
            String password = scanner.nextLine();


            System.out.print("User Type (FREE/PREMIUM) : ");
            String userType = scanner.nextLine();



            User user =
                    registrationService.registerUser(
                            name,
                            email,
                            password,
                            userType);



            userRepository.addUser(user);


            System.out.println("\nRegistration Successful.");



            // =============================
            // UC2 USER AUTHENTICATION
            // =============================


            System.out.println("\nLOGIN");


            System.out.print("Enter Email : ");
            String loginEmail = scanner.nextLine();


            System.out.print("Enter Password : ");
            String loginPassword = scanner.nextLine();



            AuthenticationContext context =
                    new AuthenticationContext(
                            new BasicAuthentication());



            Optional<User> loggedInUser =
                    context.authenticate(
                            loginEmail,
                            loginPassword,
                            userRepository);



            if(loggedInUser.isPresent()) {



                sessionManager.login(
                        loggedInUser.get());



                System.out.println(
                        "\nLogin Successful!");



                System.out.println(
                        "Welcome "
                                + sessionManager
                                .getLoggedInUser()
                                .getName());



                boolean logout = false;



                // =============================
                // MAIN APPLICATION MENU
                // =============================


                while(!logout){


                    System.out.println(
                            "\n========= MY CONTACTS MENU =========");


                    System.out.println("1. Manage Profile");
                    System.out.println("2. Create Contact");
                    System.out.println("3. View Contacts");
                    System.out.println("4. View Contact Details");
                    System.out.println("5. Edit Contact");
                    System.out.println("6. Undo Last Edit");
                    System.out.println("7. Redo Last Edit");
                    System.out.println("8. Delete Contact");
                    System.out.println("9. Logout");


                    System.out.print(
                            "Enter Choice : ");



                    int choice =
                            Integer.parseInt(
                                    scanner.nextLine());



                    switch(choice){


                        // =============================
                        // UC3 PROFILE MANAGEMENT
                        // =============================

                        case 1:


                            manageProfile(
                                    scanner,
                                    sessionManager);


                            break;



                        // =============================
                        // UC4 CREATE CONTACT
                        // =============================


                        case 2:


                            createContact(
                                    scanner,
                                    contactService);


                            break;



                        case 3:


                            System.out.println(
                                    "\nCONTACT LIST");


                            contactRepository
                                    .getAllContacts()
                                    .forEach(System.out::println);


                            break;



                        // =============================
                        // UC5 VIEW CONTACT DETAILS
                            // =============================

                        case 4:


                            viewContactDetails(
                                    scanner,
                                    contactRepository);


                            break;


                        // =============================
                        // UC6 EDIT CONTACT
                        // =============================

                        case 5:
                            editContact(
                                    scanner,
                                    contactRepository,
                                    caretaker,
                                    commandHistory);


                            break;
                        // =============================
                        // UC6 UNDO
                        // =============================

                        case 6:
                            undoEdit(
                                    caretaker);
                            break;

                        // =============================
                        // UC6 REDO
                        // =============================

                        case 7:


                            redoEdit(
                                    commandHistory);


                            break;

                        case 8:

                            deleteContact(
                                    scanner,
                                    contactRepository,
                                    deletionService);

                            break;

                        case 9:


                            sessionManager.logout();


                            logout = true;


                            System.out.println(
                                    "Logged out successfully");


                            break;



                        default:


                            System.out.println(
                                    "Invalid Choice");

                    }

                }



            }
            else{


                System.out.println(
                        "Invalid Email or Password");

            }



        }
        catch(InvalidUserException e){


            System.out.println(
                    e.getMessage());

        }
        finally{


            scanner.close();

        }

    }



    /**
     * UC3 Profile Management
     */
    private static void manageProfile(
            Scanner scanner,
            SessionManager sessionManager){



        ProfileCommandInvoker invoker =
                new ProfileCommandInvoker();



        System.out.println(
                "\n1.Update Name");
        System.out.println(
                "2.Update Email");
        System.out.println(
                "3.Change Password");
        System.out.println(
                "4.Update Preferences");


        int choice =
                Integer.parseInt(
                        scanner.nextLine());



        switch(choice){


            case 1:

                System.out.print(
                        "Enter New Name : ");

                invoker.executeCommand(
                        new UpdateNameCommand(
                                sessionManager
                                        .getLoggedInUser(),
                                scanner.nextLine()));

                break;



            case 2:


                System.out.print(
                        "Enter New Email : ");


                invoker.executeCommand(
                        new UpdateEmailCommand(
                                sessionManager
                                        .getLoggedInUser(),
                                scanner.nextLine()));

                break;



            case 3:


                System.out.print(
                        "Enter New Password : ");


                invoker.executeCommand(
                        new ChangePasswordCommand(
                                sessionManager
                                        .getLoggedInUser(),
                                scanner.nextLine()));

                break;



            case 4:


                System.out.print(
                        "Theme : ");


                String theme =
                        scanner.nextLine();


                System.out.print(
                        "Notifications : ");


                boolean notify =
                        Boolean.parseBoolean(
                                scanner.nextLine());



                invoker.executeCommand(
                        new UpdatePreferencesCommand(
                                sessionManager
                                        .getLoggedInUser(),
                                theme,
                                notify));

                break;


        }

    }



    /**
     * UC4 Create Contact
     */
    private static void createContact(
            Scanner scanner,
            ContactService contactService){



        System.out.print(
                "Contact Type (PERSON/ORGANIZATION): ");

        String type =
                scanner.nextLine();



        System.out.print(
                "Name : ");

        String name =
                scanner.nextLine();



        System.out.print(
                "Phone Type : ");

        String phoneType =
                scanner.nextLine();



        System.out.print(
                "Phone Number : ");

        String number =
                scanner.nextLine();



        System.out.print(
                "Email Type : ");

        String emailType =
                scanner.nextLine();



        System.out.print(
                "Email : ");

        String email =
                scanner.nextLine();



        System.out.print(
                "Address : ");

        String address =
                scanner.nextLine();



        System.out.print(
                "Notes : ");

        String notes =
                scanner.nextLine();



        Contact contact =
                contactService.createContact(
                        type,
                        name,
                        new PhoneNumber(
                                phoneType,
                                number),

                        new EmailAddress(
                                emailType,
                                email),

                        address,
                        notes);



        System.out.println(
                "\nContact Created Successfully");


        System.out.println(contact);

    }


    /**
     * UC5 View Contact Details
     *
     * Uses Decorator Pattern
     * for different display formats.
     */
    private static void viewContactDetails(
            Scanner scanner,
            ContactRepository contactRepository){



        System.out.println("\nAVAILABLE CONTACTS");


        contactRepository
                .getAllContacts()
                .forEach(contact -> {

                    System.out.println(
                            "ID : "
                                    + contact.getContactId());

                    System.out.println(
                            "Name : "
                                    + contact.getName());

                    System.out.println("----------------");

                });



        System.out.print(
                "\nEnter Contact ID : ");


        String id =
                scanner.nextLine();



        Optional<Contact> optionalContact =
                contactRepository.findById(
                        UUID.fromString(id));



        if(optionalContact.isPresent()){



            Contact contact =
                    optionalContact.get();



            System.out.println(
                    "\nSelect View Type");


            System.out.println(
                    "1. Normal View");


            System.out.println(
                    "2. Uppercase View");


            System.out.println(
                    "3. Mask Email View");


            System.out.print(
                    "Choice : ");


            int choice =
                    Integer.parseInt(
                            scanner.nextLine());



            ContactView view;



            switch(choice){



                case 1:


                    view =
                            new BasicContactView(
                                    contact);


                    break;



                case 2:


                    view =
                            new UpperCaseDecorator(
                                    new BasicContactView(
                                            contact));


                    break;



                case 3:


                    view =
                            new MaskedEmailDecorator(
                                    new BasicContactView(
                                            contact));


                    break;



                default:


                    System.out.println(
                            "Invalid View Type");


                    return;

            }



            System.out.println(
                    "\n========= CONTACT DETAILS =========");


            System.out.println(
                    view.display());


        }
        else{


            System.out.println(
                    "Contact not found.");

        }

    }


    /**
     * UC6 Edit Contact
     *
     * Uses Command Pattern
     * and Memento Pattern.
     */
    private static void editContact(
            Scanner scanner,
            ContactRepository repository,
            ContactCaretaker caretaker,
            CommandHistory commandHistory){



        System.out.println("\nCONTACT LIST");


        repository.getAllContacts()
                .forEach(contact -> {

                    System.out.println(
                            "ID : "
                                    + contact.getContactId());

                    System.out.println(
                            "Name : "
                                    + contact.getName());

                });



        System.out.print(
                "\nEnter Contact ID : ");


        UUID id =
                UUID.fromString(
                        scanner.nextLine());



        Optional<Contact> optionalContact =
                repository.findById(id);



        if(optionalContact.isPresent()){


            Contact contact = optionalContact.get();
            System.out.print("Enter New Name : ");
            String newName = scanner.nextLine();
            Command command =new EditContactCommand(
                            contact,
                            newName,
                            caretaker);
            // Execute command
            command.execute();
            // Store command for redo
            commandHistory.push(command);
        }
        else{
            System.out.println("Contact not found");
        }
    }

    /**
     * Undo last contact modification
     *
     * Uses Memento Pattern
     */
    private static void undoEdit(
            ContactCaretaker caretaker){
        ContactMemento memento = caretaker.undo();
        if(memento != null) {
            Contact oldContact = memento.getState();
            System.out.println("\nUndo Successful");
            System.out.println(oldContact);
        }
        else{
            System.out.println("No operation available for undo");
        }
    }

    /**
     * Redo last command
     *
     * Uses Command Pattern
     */
    private static void redoEdit(
            CommandHistory history){
        Command command = history.pop();
        if(command != null){
            command.execute();
            System.out.println("Redo Successful");
        }
        else{
            System.out.println("No operation available for redo");
        }
    }


    /**
     * UC7 Delete Contact
     */
    private static void deleteContact(
            Scanner scanner,
            ContactRepository repository,
            ContactDeletionService deletionService) {
        if (repository.getAllContacts().isEmpty()) {
            System.out.println("\nNo Contacts Available.");
            return;
        }

        System.out.println("\nAVAILABLE CONTACTS");
        repository.getAllContacts()
                .forEach(contact -> {

                    System.out.println(
                            "ID : "
                                    + contact.getContactId());
                    System.out.println(
                            "Name : "
                                    + contact.getName());

                    System.out.println("----------------------");
                });

        System.out.print("Enter Contact ID : ");

        UUID id = UUID.fromString(scanner.nextLine());

        System.out.println("\nDelete Type");

        System.out.println("1. Soft Delete");

        System.out.println("2. Hard Delete");

        System.out.print("Choice : ");

        int choice =
                Integer.parseInt(
                        scanner.nextLine());

        System.out.print(
                "\nAre you sure (Y/N) : ");

        String confirm =
                scanner.nextLine();

        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println(
                    "Delete Cancelled.");
            return;
        }
        try {
            switch (choice) {
                case 1:
                    deletionService.softDelete(id);
                    break;
                case 2:
                    deletionService.hardDelete(id);
                    break;
                default:
                    System.out.println(
                            "Invalid Choice");
            }
        } catch (InvalidUserException e) {
            System.out.println(
                    e.getMessage());
        }
    }
}