package fr.istic.aco.editor;

import java.util.List;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.mementos.Memento;

public class UndoManagerImpl implements UndoManager {
    List<Pair<Command, Memento>> pastCommands;
    List<Pair<Command, Memento>> futureCommands;

    /**
     * Stores a command and its memento in the undo manager.
     * @param command
     */
    public void store(Pair<Command, Memento> command) {
        
    }

    /**
     * Undoes the last command.
     */
    public void undo(){

    }

    /**
     * Redoes the last undone command.
     */
    public void redo(){

    }
}
