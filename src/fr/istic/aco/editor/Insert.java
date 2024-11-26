package fr.istic.aco.editor;

import java.util.logging.Logger;

public class Insert implements Command {
    private Engine engine;
    private UserInterface userInterface;

    public Insert(Engine engine, UserInterface userInterface) {
        this.engine = engine;
        this.userInterface = userInterface;
    }

    @Override
    public void execute() {
        this.engine.insert(this.userInterface.getText());
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");
    }
}