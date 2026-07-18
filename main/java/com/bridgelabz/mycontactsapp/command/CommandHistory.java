package com.bridgelabz.mycontactsapp.command;


import java.util.Stack;


/**
 * Maintains executed commands.
 *
 * Used for redo operations.
 */
public class CommandHistory {


    private Stack<Command> history =
            new Stack<>();



    public void push(Command command){

        history.push(command);
    }



    public Command pop(){


        if(!history.isEmpty()){

            return history.pop();
        }


        return null;
    }

}