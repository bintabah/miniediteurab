package fr.istic.aco.editor;

public class Insert implements Command {
    private Engine engine;
    private UserInterface userInterface;

    public Insert(Engine engine, UserInterface userInterface) {
        this.engine = Engine;
        this.userInterface = userInterface;
    }

    @Override
    public void execute() {
        this.engine.insert(this.userInterface.getText());
    }

    
}
