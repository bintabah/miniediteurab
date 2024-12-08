package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Pair;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.Selection;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.CutMemento;
import fr.istic.aco.editor.mementos.Memento;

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

        manager.store(new Pair<>(this, this.getMemento()));
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento capturing the state of the current selection.
     * 
     * The memento stores the beginning and end indices of the selection, which
     * can be used to restore the selection state during replaying.
     * 
     * @return The memento encapsulating the selection state.
     */
    public Memento getMemento() {
        Selection selection = engine.getSelection();
        return new CutMemento(selection.getBeginIndex(), selection.getEndIndex());
    }

    /**
     * Restores the state of the selection from a memento.
     * 
     * This method sets the beginning and end indices of the selection
     * based on the saved state in the provided memento.
     * 
     * @param memento The memento containing the saved selection state.
     */
    public void setMemento(Memento memento) {
        engine.cutSelectedText();
    }
}
