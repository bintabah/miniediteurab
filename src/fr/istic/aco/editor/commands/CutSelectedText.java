package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.CutMemento;
import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code CutSelectedText} class represents a command to cut the currently selected text.
 * It implements the {@link Command} interface.
 */
public class CutSelectedText implements Command {
    private Engine engine;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Constructs a new {@code CutSelectedText} command.
     * 
     * @param engine   The text editor engine responsible for cutting the selection.
     * @param recorder The recorder to track and replay commands.
     */
    public CutSelectedText(Engine engine, Recorder recorder, UndoManager manager) {
        this.engine = engine;
        this.recorder = recorder;
        this.manager = manager;
    }

    /**
     * Executes the command to cut the currently selected text.
     * 
     * The selected text is removed from the buffer and saved to the clipboard.
     * If the recorder is in recording mode, the command is saved for playback.
     */
    @Override
    public void execute() {
        engine.cutSelectedText();
        System.out.println("Selection cutted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", clipBoard:\"" + engine.getClipboardContents() + "\" \n");

        if (!manager.isReplaying()) {
            manager.store(new Pair<>(this, this.getMemento()));
        }
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento to cut command.
     */
    public Memento getMemento() {
        return new CutMemento();
    }

    /**
     * Restores the memento.
     * @param memento The memento containing the saved cut command.
     */
    public void setMemento(Memento memento) {
       //
    }
}
