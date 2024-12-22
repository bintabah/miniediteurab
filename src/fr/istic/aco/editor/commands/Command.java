package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.mementos.Memento;

/**
 * Command - Represents an operation that can be executed on the editor.
 */
public interface Command {
    /**
     * Executes the command.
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
