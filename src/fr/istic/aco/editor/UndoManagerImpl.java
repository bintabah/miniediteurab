package fr.istic.aco.editor;

import java.util.ArrayList;
import java.util.List;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.mementos.Memento;

public class UndoManagerImpl implements UndoManager {
    List<Pair<Command, Memento>> pastCommands;
    List<Pair<Command, Memento>> futureCommands;
    private Engine engine;

    public UndoManagerImpl(Engine engine) {
        this.pastCommands = new ArrayList<>();
        this.futureCommands = new ArrayList<>();
        this.engine = engine;
    }

    /**
     * Stores a command and its memento in the undo manager.
     * @param command
     */
    public void store(Pair<Command, Memento> command) {
        pastCommands.add(command);
        futureCommands.clear();
    }

    /**
     * Undoes the last command.
     */
    public void undo(){
        if (!pastCommands.isEmpty()) {
            Pair<Command, Memento> lastCommand = pastCommands.remove(pastCommands.size() - 1);
            futureCommands.add(0, lastCommand);
            resetEngineAndReapply();
        }
    }

    /**
     * Redoes the last undone command.
     */
    public void redo(){
        if (!futureCommands.isEmpty()) {
            Pair<Command, Memento> commandToRedo = futureCommands.remove(0);
            pastCommands.add(commandToRedo);
            commandToRedo.getFirst().execute();
        }
    }

    private void resetEngineAndReapply() {
        engine.reset(); 
        for (Pair<Command, Memento> command : pastCommands) {
            Command cmd = command.getFirst();
            Memento memento = command.getSecond();
            cmd.setMemento(memento);
            cmd.execute();
        }
    }
}
