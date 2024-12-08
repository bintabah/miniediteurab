package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Pair;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.PasteClipboardMemento;

public class PasteClipboard implements Command {
    private Engine engine;
    private Recorder recorder;
    private Memento m;
    private UndoManager manager;

    /**
     * Constructor for the paste clipboard command.
     * 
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
     * If recording is enabled, it saves the command. If the recorder is replaying,
     * it prints a replay message.
     */
    @Override
    public void execute() {
        engine.pasteClipboard();
        System.out.println("Clipboard pasted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", bufferEndIndex:" + engine.getSelection().getBufferEndIndex() + " \n");

        manager.store(new Pair<>(this, this.getMemento()));
        if (recorder.isRecording()) {
            recorder.save(this);
        } else if (recorder.isReplaying()) {
            System.out.println("Replaying PasteClipboard Command");
        }
    }

    /**
     * Creates a memento to store the state of the selection before the paste
     * operation.
     * 
     * @return A {@link Memento} representing the state of the selection.
     */
    public Memento getMemento() {
        this.m = new PasteClipboardMemento(this.engine.getSelection().getBeginIndex(),
                this.engine.getSelection().getEndIndex());
        return m;
    }

    /**
     * Restores the state of the selection from the given memento.
     * 
     * @param memento The memento containing the state of the selection.
     */
    public void setMemento(Memento memento) {
        this.engine.getSelection().setBeginIndex(engine.getSelection().getBeginIndex());
        this.engine.getSelection().setEndIndex(engine.getSelection().getEndIndex());
    }
}
