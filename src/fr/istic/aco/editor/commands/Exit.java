package fr.istic.aco.editor.commands;
 
import fr.istic.aco.editor.mementos.Memento;
 
/**
 * Exit - Represents the command to exit the editor.
 */
public class Exit implements Command {
 
    /**
     * Constructs a new {@code Exit} command.
     */
    public Exit() {
        //no need to initialize anything
    }
    
    /**
     * Executes the command to exit the editor.
     */
    @Override
    public void execute() {
        System.out.println("Exiting the editor...");
        System.exit(0);
    }
 
    /**
     * No memento to set for the exit command.
     */
    @Override
    public void setMemento(Memento memento) {
        //no memento to set
    }

    /**
     * No memento to return for the exit command.
     */
    @Override
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}
 