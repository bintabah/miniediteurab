package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UserInterface;

/**
 * SelectionChange class
 * A command that changes the selection range in the buffer.
 */
public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;

    /**
     * Constructs a new {@code SelectionChange} command.
     * @param engine        the text editor engine
     * @param userInterface the user interface to retrieve the selection indices
     */
    public SelectionChange(Engine engine, UserInterface userInterface) {
        this.engine = engine;
        this.userInterface = userInterface;
    }

    /**
     * Executes the selection change command, updating the selection range in the buffer
     * based on indices provided by the user interface.
     */
    public void execute() {
        engine.getSelection().setBeginIndex(userInterface.getBegin());
        engine.getSelection().setEndIndex(userInterface.getEnd());
        System.out.println("Selection done!");
        int beginIndex = engine.getSelection().getBeginIndex();
        int endIndex = engine.getSelection().getEndIndex();
        System.out.println("beginIndex:" + beginIndex + ", endIndex:" + endIndex + ", content:" + "\"" + engine.getBufferContents().substring(beginIndex, endIndex) + "\"" + " \n");
    }
}
