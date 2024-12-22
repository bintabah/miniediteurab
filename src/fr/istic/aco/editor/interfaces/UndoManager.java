package fr.istic.aco.editor.interfaces;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.mementos.Memento;

public interface UndoManager {

    /**
     * Stores a command and its memento in the undo manager.
     * @param command
     */
    public void store(Pair<Command, Memento> command);

    /**
     * Undoes the last command.
     */
    public void undo();

    /**
     * Redoes the last undone command.
     */
    public void redo();

    public boolean isReplaying();
}
