package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;

/**
 * CopySelectedText class
 * A command that copies the currently selected text to the clipboard.
 */
public class CopySelectedText implements Command {
    private Engine engine;

    /**
     * Constructs a new {@code CopySelectedText} command with the specified engine.
     * @param engine the text editor engine responsible for managing the buffer
     *               and clipboard
     */
    public CopySelectedText(Engine engine) {
        this.engine = engine;
    }

    /**
     * Executes the copy command, saving the currently selected text to the clipboard.
     * This operation does not modify the buffer.
     */
    @Override
    public void execute() {
        this.engine.copySelectedText();
        System.out.println("Selection copied!" + "\n");
    }
}
