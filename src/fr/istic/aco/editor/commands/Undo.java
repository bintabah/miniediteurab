package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Undo} class represents a command to undo the last command that was executed.
 * It implements the {@link Command} interface.
 */
public class Undo implements Command {
    private UndoManager manager;

    /**
     * Constructor for the Undo command.
     * @param manager The UndoManger responsible for managing the undoing commands process.
     */
    public Undo(UndoManager manager) {
        this.manager = manager;
    }

    /**
     * Executes the undo command.
     */
    @Override
    public void execute() {
        this.manager.undo();
        System.out.println("Last command canceled ....." + "\n");
    }

    /**
     * No memento to set for the undo command.
     */
    public void setMemento(Memento memento) {
        //no memento to set
    }

    /**
     * No memento to return for the undo command.
     */
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}