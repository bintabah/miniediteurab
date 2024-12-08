package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.Memento;

public class Redo implements Command {
    private UndoManager manager;
    private Memento m;

    /**
     * Constructor for the Redo command.
     * 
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

    public void setMemento(Memento memento) {
        //no memento to set
    }

    public Memento getMemento() {
        //no memento to return
        return null;
    }
}