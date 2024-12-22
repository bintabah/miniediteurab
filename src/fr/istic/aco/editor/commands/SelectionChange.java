package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.interfaces.UserInterface;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.SelectionChangeMemento;

/**
 * The {@code SelectionChange} class represents a command to change the selection indices.
 * It implements the {@link Command} interface.
 */
public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Constructor for the selection change command.
     * @param engine        The engine that manages the selection.
     * @param userInterface The user interface that provides the selection indices.
     * @param recorder      The recorder to save the command for undo/redo.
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
        int beginIndex = userInterface.getBegin();
        int endIndex = userInterface.getEnd();

        engine.getSelection().setBeginIndex(beginIndex);
        engine.getSelection().setEndIndex(endIndex);
        System.out.println("Selection done!");

        if (!manager.isReplaying()) {
            manager.store(new Pair<>(this, this.getMemento()));
        }
        System.out.println("beginIndex:" + beginIndex + ", endIndex:" + endIndex + ", bufferEndIndex:" + engine.getSelection().getBufferEndIndex() + ", selection:" + "\"" + engine.getBufferContents().substring(beginIndex, endIndex) + "\"" + " \n");

        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    /**
     * Creates a memento to store the state of the selection.
     * @return A {@link Memento} representing the selection indices.
     */
    public Memento getMemento() {
        return new SelectionChangeMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }

    /**
     * Restores the selection state from the given memento.
     * @param memento The memento containing the state of the selection.
     */
    public void setMemento(Memento memento) {
        SelectionChangeMemento selectionMemento = (SelectionChangeMemento) memento;
        int begin = selectionMemento.getBeginIndex();
        int end = selectionMemento.getEndIndex();

        if ((engine.getSelection().getBufferBeginIndex() < begin) && (engine.getSelection().getBufferEndIndex() < end)){
            System.out.println("Cette selection est illégale");
            throw new IllegalArgumentException();
        } else {
            userInterface.setBegin(begin);
            userInterface.setEnd(end);
        }
    }
}
