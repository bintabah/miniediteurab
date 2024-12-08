package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Pair;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.mementos.DeleteMemento;
import fr.istic.aco.editor.mementos.Memento;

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

        manager.store(new Pair<>(this, this.getMemento()));
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento to store the state of the selection before deletion.
     * 
     * @return A {@link Memento} representing the state of the selection before
     *         deletion.
     */
    public Memento getMemento() {
        return new DeleteMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }

    /**
     * Restores the state of the selection from the provided memento.
     * 
     * @param memento The memento that holds the state to restore.
     */
    public void setMemento(Memento memento) {
        engine.delete();
    }
}
