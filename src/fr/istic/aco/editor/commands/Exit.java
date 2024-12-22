package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Exit} class represents an Exit command that exits the editor.
 * It implements the {@link Command} interface.
 */
public class Exit implements Command {

    /**
     * Constructor to create an Exit command.
     */
    public Exit() {
        //no need to initialize anything
    }
    
    /**
     * Executes the command to exit the editor.
     */
    @Override
    public void execute() {
        System.out.println("Exiting the editor...");
        System.exit(0);
    }

    /**
     * No memento to set for the Exit command.
     */
    public void setMemento(Memento memento) {
        //no memento to set
    }

    /**
     * No memento to return for the Exit command.
     */
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}