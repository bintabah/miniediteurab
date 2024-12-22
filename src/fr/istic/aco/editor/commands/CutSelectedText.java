package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;

/**
 * CopySelectedText class
 * A command that copies the currently selected text to the clipboard.
 */
public class CutSelectedText implements Command {
    private Engine engine;

    /**
     * Constructs a new {@code CutSelectedText} command with the specified engine.
     * @param engine the text editor engine responsible for managing the buffer
     *               and clipboard
     */
    public CutSelectedText(Engine engine) {
        this.engine = engine;
    }

    /**
     * Executes the cut command, removing the selected text from the buffer and
     * saving it to the clipboard. The buffer contents and the operation result
     * are logged to the console.
     */
    @Override
    public void execute() {
        engine.cutSelectedText();
        System.out.println("Selection cutted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
    }
}
