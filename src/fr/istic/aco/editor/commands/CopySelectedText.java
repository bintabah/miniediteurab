package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;import fr.istic.aco.editor.mementos.CopyMemento;
import fr.istic.aco.editor.mementos.Memento;

public class CopySelectedText implements Command {
    private Engine engine;
    private Recorder recorder;

    /**
     * Constructs a new {@code CopySelectedText} command.
     * 
     * @param engine
     * @param recorder
     */
    public CopySelectedText(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    /**
     * Executes the command to copy the currently selected text.
     * 
     * If the recorder is in recording mode, saves the command for potential
     * playback.
     */
    /**
     * Executes the command to copy the currently selected text.
     * 
     * If the recorder is in recording mode, saves the command for potential
     * playback.
     */
    @Override
    public void execute() {
        this.engine.copySelectedText();
        System.out.println("Selection copied!");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", clipBoard:\"" + engine.getClipboardContents() + "\" \n");

        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento capturing the state of the current copy command.
     */
    public Memento getMemento() {
        return new CopyMemento();
    }
 
    /**
     * Restores the state of the copy command from a memento.
     */
    public void setMemento(Memento memento) {
        //
    }
}
