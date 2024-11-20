package fr.istic.aco.editor;

public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;

    public SelectionChange(Engine engine, UserInterface userInterface) {
        this.engine = engine;
        this.userInterface = userInterface;
    }

    public void execute() {
        engine.getSelection().setEndIndex(userInterface.getEnd());
        engine.getSelection().setBeginIndex(userInterface.getBegin());
    }
}
