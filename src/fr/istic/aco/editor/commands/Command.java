package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.mementos.Memento;

public interface Command {
    
    void execute();
    Memento getMemento();
    void setMemento(Memento memento);
}
