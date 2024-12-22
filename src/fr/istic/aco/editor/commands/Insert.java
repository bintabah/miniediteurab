package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UserInterface;
import fr.istic.aco.editor.mementos.InsertMemento;
import fr.istic.aco.editor.mementos.Memento;

/**
 * Insert - Represents the command to insert text into the buffer.
 */
public class Insert implements Command {
    private Engine engine;
    private UserInterface userInterface;
    private Recorder recorder;
    private Memento m;

    /**
     * Constructor for the insert command.
     * @param engine        The engine that manages the buffer.
     * @param userInterface The user interface providing the text to be inserted.
     * @param recorder      The recorder to save the commands.
     */
    public Insert(Engine engine, UserInterface userInterface, Recorder recorder) {
        this.engine = engine;
        this.userInterface = userInterface;
        this.recorder = recorder;
    }

    /**
     * Executes the insert command by inserting text into the buffer.
     * If the recorder is active, it saves the command.
     */
    @Override
    public void execute() {
        engine.insert(this.userInterface.getText());
        if (recorder.isRecording()) {
            recorder.save(this);
        }

        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"");
        System.out.println("beginIndex:" + engine.getSelection().getBeginIndex() + ", endIndex:" + engine.getSelection().getEndIndex() + ", bufferEndIndex:" + engine.getSelection().getBufferEndIndex() + " \n");
    }

    /**
     * Creates a memento to store the inserted text.
     * @return A {@link Memento} representing the inserted text.
     */
    public Memento getMemento() {
        this.m = new InsertMemento(this.userInterface.getText());
        return m;
    }

    /**
     * Restores the inserted text from the given memento.
     * @param memento The memento containing the state of the inserted text.
     */
    public void setMemento(Memento memento) {
        this.m = memento;
        this.userInterface.setText(((InsertMemento) memento).getText());
    }
}