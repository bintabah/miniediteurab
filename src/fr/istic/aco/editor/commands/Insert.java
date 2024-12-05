package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.UserInterface;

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
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + " \n");
    }
}