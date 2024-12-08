package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.Memento;

public class Undo implements Command {
    private UndoManager manager;
    private Memento m;

    /**
     * Constructor for the Undo command.
     * 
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

    public void setMemento(Memento memento) {
        //no memento to set
    }

    public Memento getMemento() {
        //no memento to return
        return null;
    }
}