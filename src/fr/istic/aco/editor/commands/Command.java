package fr.istic.aco.editor.commands;

public interface Command {
    /**
     * Executes the action encapsulated by the command.
     * 
     * This method is called to perform the operation defined by the command.
     */
    void execute();
}
