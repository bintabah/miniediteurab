package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.UserInterface;

public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;

    public SelectionChange(Engine engine, UserInterface userInterface) {
        this.engine = engine;
        this.userInterface = userInterface;
    }

    public void execute() {
        engine.getSelection().setBeginIndex(userInterface.getBegin());
        engine.getSelection().setEndIndex(userInterface.getEnd());
        System.out.println("Selection done!");
        int beginIndex = engine.getSelection().getBeginIndex();
        int endIndex = engine.getSelection().getEndIndex();
        System.out.println("beginIndex:" + beginIndex + ", endIndex:" + endIndex + ", content:" + "\"" + engine.getBufferContents().substring(beginIndex, endIndex) + "\"" + " \n");
    }
}
