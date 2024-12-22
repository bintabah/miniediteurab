package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Redo} class represents a command to redo the last command that was undone.
 * It implements the {@link Command} interface.
 */
public class Redo implements Command {
    private UndoManager manager;

    /**
     * Constructor for the Redo command.
     * @param manager The UndoManger responsible for managing the undoing commands process.
     */
    public Redo(UndoManager manager) {
        this.manager = manager;
    }

    /**
     * Executes the Redo command.
     */
    @Override
    public void execute() {
        this.manager.redo();
        System.out.println("Last command cancelled redone ....." + "\n");
    }

    /**
     * No memento to set for the Redo command.
     */
    public void setMemento(Memento memento) {
        //no memento to set
    }

    /**
     * No memento to return for the Redo command.
     */
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}