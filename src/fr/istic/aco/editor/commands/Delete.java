package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;

/**
 * Delete class
 * A command that deletes the currently selected text from the buffer.
 */
public class Delete implements Command {
    private Engine engine;

    /**
     * Constructs a new {@code Delete} command with the specified engine.
     * @param engine the text editor engine responsible for managing the buffer
     *               and selection
     */
    public Delete(Engine engine) {
        this.engine = engine;
    }

    /**
     * Executes the delete command, removing the selected text from the buffer.
     * The updated buffer contents and the operation result are logged to the console.
     */
    public void execute() {
        engine.delete();
        System.out.println("Selection deleted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"" + " \n");
    }
}
