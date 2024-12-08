package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Pair;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.UserInterface;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.SelectionChangeMemento;

public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Constructor for the selection change command.
     * 
     * @param engine        The engine that manages the selection.
     * @param userInterface The user interface that provides the selection indices.
     * @param recorder      The recorder to save the command for undo/redo
     *                      functionality.
     */
    public SelectionChange(Engine engine, UserInterface userInterface, Recorder recorder, UndoManager manager) {
        this.engine = engine;
        this.userInterface = userInterface;
        this.recorder = recorder;
        this.manager = manager;
    }

    /**
     * Executes the selection change command by updating the selection indices
     * in the engine based on user input.
     * If recording is enabled, it saves the command.
     */
    public void execute() {
        engine.getSelection().setBeginIndex(userInterface.getBegin());
        engine.getSelection().setEndIndex(userInterface.getEnd());
        System.out.println("Selection done!");

        manager.store(new Pair<>(this, this.getMemento()));
        int beginIndex = engine.getSelection().getBeginIndex();
        int endIndex = engine.getSelection().getEndIndex();
        System.out.println("beginIndex:" + beginIndex + ", endIndex:" + endIndex + ", bufferEndIndex:" + engine.getSelection().getBufferEndIndex() + ", content:" + "\"" + engine.getBufferContents().substring(beginIndex, endIndex) + "\"" + " \n");

        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento to store the state of the selection.
     * 
     * @return A {@link Memento} representing the selection indices.
     */
    public Memento getMemento() {
        return new SelectionChangeMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }

    /**
     * Restores the selection state from the given memento.
     * 
     * @param memento The memento containing the state of the selection.
     */
    public void setMemento(Memento memento) {
        if ((engine.getSelection().getBufferBeginIndex() < ((SelectionChangeMemento) memento).getBeginIndex()) 
        && (engine.getSelection().getBufferEndIndex() < ((SelectionChangeMemento) memento).getEndIndex())){
            System.out.println("Cette selection est illégale" + "\n");
        } else {
            engine.getSelection().setBeginIndex(((SelectionChangeMemento) memento).getBeginIndex());
            engine.getSelection().setEndIndex(((SelectionChangeMemento) memento).getEndIndex());
        }
    }
}
