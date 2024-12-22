package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Command} interface represents a command that can be executed and undone.
 */
public interface Command {
    /**
     * Executes the action encapsulated by the command.
     * 
     * This method is called to perform the operation defined by the command.
     */
    void execute();

    /**
     * 
     * @return a {@link Memento} representing the state of the command.
     */
    Memento getMemento();
    
    /**
     * Restores the state of the command from a memento.
     */
    void setMemento(Memento m);
}
