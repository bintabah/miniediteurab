package fr.istic.aco.editor;

public interface Command {
    
    void execute();
    Memento getMemento();
}
