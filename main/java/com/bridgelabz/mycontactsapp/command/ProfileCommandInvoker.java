package com.bridgelabz.mycontactsapp.command;

/**
 * Invoker Class
 *
 * The invoker does not know how the command works.
 * It simply executes the command object.
 */
public class ProfileCommandInvoker {

    /**
     * Executes the given command.
     *
     * @param command Command object
     */
    public void executeCommand(Command command) {

        command.execute();
    }
}