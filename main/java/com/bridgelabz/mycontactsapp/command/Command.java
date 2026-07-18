package com.bridgelabz.mycontactsapp.command;

/**
 * Command Interface
 *
 * Every profile update operation
 * (Update Name, Email, Password, etc.)
 * will implement this interface.
 */
public interface Command {

    /**
     * Executes the requested operation.
     */
    void execute();
}