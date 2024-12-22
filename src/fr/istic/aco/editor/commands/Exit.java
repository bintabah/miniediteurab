package fr.istic.aco.editor.commands;
 
import fr.istic.aco.editor.mementos.Memento;
 
public class Exit implements Command {
 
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
 
    public void setMemento(Memento memento) {
        //no memento to set
    }
 
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}
 