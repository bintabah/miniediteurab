package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UserInterface;

/**
 * Insert class
 * A command that inserts text into the buffer.
 */
public class Insert implements Command {
    private Engine engine;
    private UserInterface userInterface;

    /**
     * Constructs a new {@code Insert} command.
     * @param engine        the text editor engine responsible for managing the buffer and selection
     * @param userInterface the user interface to retrieve the text to be inserted
     */
    public Insert(Engine engine, UserInterface userInterface) {
        this.engine = engine;
        this.userInterface = userInterface;
    }

    /**
     * Executes the insert command, retrieving the text from the user interface and
     * inserting it into the buffer. If there is a selection, the selected text is replaced.
     */
    @Override
    public void execute() {
        this.engine.insert(this.userInterface.getText());
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + " \n");
    }
}