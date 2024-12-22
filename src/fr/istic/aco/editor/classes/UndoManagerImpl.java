package fr.istic.aco.editor.classes;

import java.util.ArrayList;
import java.util.List;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.Memento;

/**
 * Implementation of the UndoManager interface.
 * Manages the undo and redo functionality for a text editor using the Command
 * and Memento design patterns.
 */
public class UndoManagerImpl implements UndoManager {
    List<Pair<Command, Memento>> pastCommands;
    List<Pair<Command, Memento>> futureCommands;
    private Engine engine;
    private boolean isReplaying;

    /**
     * Constructor for the UndoManagerImpl class.
     * 
     * @param engine The engine that manages the buffer.
     */
    public UndoManagerImpl(Engine engine) {
        this.pastCommands = new ArrayList<>();
        this.futureCommands = new ArrayList<>();
        this.engine = engine;
        this.isReplaying = false;
    }

    /**
     * Stores a command and its associated memento in the undo manager.
     * Clears the list of future commands since adding a new command
     * invalidates the redo stack.
     * 
     * @param command The pair of command and memento to store.
     */
    public void store(Pair<Command, Memento> command) {
        pastCommands.add(command);
        futureCommands.clear();
    }

    /**
     * Undoes the last executed command by removing it from the past commands
     * list and adding it to the future commands list.
     * Re-applies all remaining past commands to restore the engine's state.
     */
    public void undo(){
        if (!pastCommands.isEmpty()) {
            Pair<Command, Memento> lastCommand = pastCommands.remove(pastCommands.size() - 1);
            futureCommands.add(0, lastCommand);
            resetEngineAndReapply();
        }
    }

    /**
     * Redoes the last undone command by moving it from the future commands list
     * to the past commands list and re-executing it.
     * Ensures that commands executed during replay mode do not trigger new stores.
     */
    public void redo() {
        if (!futureCommands.isEmpty()) {
            isReplaying = true;
            Pair<Command, Memento> commandToRedo = futureCommands.remove(0);
            pastCommands.add(commandToRedo);
            commandToRedo.getFirst().setMemento(commandToRedo.getSecond());
            commandToRedo.getFirst().execute();
            isReplaying = false; 
        }
    }

    /**
     * Indicates whether the undo manager is currently in replay mode.
     * Replay mode is used during undo or redo operations to prevent storing
     * commands again.
     * 
     * @return true if the manager is replaying, false otherwise.
     */
    @Override
    public boolean isReplaying() {
        return isReplaying;
    }

    /**
     * Resets the engine to its initial state and re-applies all past commands
     * in order to restore the current state of the editor.
     * Ensures replay mode is active during the operation to avoid re-storing
     * commands.
     */
    private void resetEngineAndReapply() {
        isReplaying = true;
        engine.reset(); 
        for (Pair<Command, Memento> command : pastCommands) {
            command.getFirst().setMemento(command.getSecond());
            command.getFirst().execute();
        }
        isReplaying = false;
    }
}