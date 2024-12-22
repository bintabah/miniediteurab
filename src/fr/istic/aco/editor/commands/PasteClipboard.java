package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;

/**
 * PasteClipboard class
 * A command that pastes the contents of the clipboard into the buffer.
 */
public class PasteClipboard implements Command {
    private Engine engine;

    /**
     * Constructs a new {@code PasteClipboard} command with the specified engine.
     * @param engine the text editor engine responsible for managing the buffer
     *               and clipboard
     */
    public PasteClipboard(Engine engine) {
        this.engine = engine;
    }

    /**
     * Executes the paste command, inserting the contents of the clipboard into
     * the buffer.
     */
    @Override
    public void execute() {
        engine.pasteClipboard();
        System.out.println("Clipboard pasted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
    }
}
