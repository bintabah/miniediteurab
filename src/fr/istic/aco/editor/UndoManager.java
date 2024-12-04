package fr.istic.aco.editor;

import java.util.List;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.mementos.Memento;

public class UndoManager {
    List<Pair<Command, Memento>> pastCommands;
    List<Pair<Command, Memento>> futureCommands;

    public void store(Pair<Command, Memento> command) {
        
    }

    public void undo(){

    }

    public void redo(){

    }
}
