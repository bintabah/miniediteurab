package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.PasteClipboardMemento;

/**
 * The {@code PasteClipboard} class represents a command to paste the content of the clipboard
 * into the editor's buffer at the current selection position.
 * It implements the {@link Command} interface.
 */
public class PasteClipboard implements Command {
    private Engine engine;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Constructor for the paste clipboard command.
     * @param engine   The engine that manages the buffer.
     * @param recorder The recorder to save the command for undo/redo functionality.
     */
    public PasteClipboard(Engine engine, Recorder recorder, UndoManager manager) {
        this.engine = engine;
        this.recorder = recorder;
        this.manager = manager;
    }

    /**
     * Executes the paste clipboard command by pasting content from the clipboard
     * into the editor's buffer at the current selection position.
     * If recording is enabled, it saves the command.
     */
    @Override
    public void execute() {
        engine.pasteClipboard();
        System.out.println("Clipboard pasted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", bufferEndIndex:" + engine.getSelection().getBufferEndIndex() + " \n");

        if (!manager.isReplaying()) {
            manager.store(new Pair<>(this, this.getMemento()));
        }
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento to store the state of the clipboard before the paste operation.
     * @return A {@link Memento} representing the clipboard state.
     */
    public Memento getMemento() {
        return new PasteClipboardMemento();
    }

    /**
     * Restores the clipboard content from the given memento.
     * @param memento The memento containing the clipboard state.
     */
    public void setMemento(Memento memento) {
        //
    }
}
