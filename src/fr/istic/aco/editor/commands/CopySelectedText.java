package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Pair;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.CopyMemento;
import fr.istic.aco.editor.mementos.Memento;

public class CopySelectedText implements Command {
    private Engine engine;
    private Recorder recorder;
    private Memento m;
    private UndoManager manager;

    /**
     * Constructs a new {@code CopySelectedText} command.
     * 
     * @param engine
     * @param recorder
     */
    public CopySelectedText(Engine engine, Recorder recorder, UndoManager manager) {
        this.engine = engine;
        this.recorder = recorder;
        this.manager = manager;
    }

    /**
     * Executes the command to copy the currently selected text.
     * 
     * If the recorder is in recording mode, saves the command for potential
     * playback.
     */
    @Override
    public void execute() {
        this.engine.copySelectedText();
        System.out.println("Selection copied!" + "\n");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", clipBoard:\"" + engine.getClipboardContents() + "\" \n");

        manager.store(new Pair<>(this, this.getMemento()));
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento capturing the state of the current selection.
     * 
     * This memento can be used to restore the selection's state during replaying.
     * 
     * @return The memento encapsulating the selection state.
     */
    public Memento getMemento() {
        this.m = new CopyMemento(this.engine.getSelection().getBeginIndex(), this.engine.getSelection().getEndIndex());
        return m;
    }
 
    /**
     * Restores the state of the selection from a memento.
     * 
     * @param memento The memento containing the saved selection state.
     */
    public void setMemento(Memento memento) {
        engine.copySelectedText();
    }
}
