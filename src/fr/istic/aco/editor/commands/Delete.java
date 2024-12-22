package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.mementos.DeleteMemento;
import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Delete} class represents a command to delete the currently selected text.
 * It implements the {@link Command} interface.
 */
public class Delete implements Command {
    private Engine engine;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Constructor for the delete command.
     * 
     * @param engine   The editor where the deletion should take place.
     * @param recorder The recorder that keeps track of the actions.
     */
    public Delete(Engine engine, Recorder recorder, UndoManager manager) {
        this.engine = engine;
        this.recorder = recorder;
        this.manager = manager;
    }

    /**
     * Executes the delete command by calling the {@link Engine#delete()} method.
     * After the deletion, it prints a message and saves the action if recording is
     * enabled.
     */
    public void execute() {
        engine.delete();
        System.out.println("Selection deleted!");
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
     * Creates a memento for deletion.
     */
    public Memento getMemento() {
        return new DeleteMemento();
    }

    /**
     * Restores the state of the deletion.
     */
    public void setMemento(Memento memento) {
        //
    }
}