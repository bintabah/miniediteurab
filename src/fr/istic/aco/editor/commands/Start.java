package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.mementos.Memento;

/**
 * The {@code Start} class represents a command to start recording.
 * It implements the {@link Command} interface.
 */
public class Start implements Command {
    private Recorder recorder;

    /**
     * Constructor for the start recording command.
     * @param recorder The recorder responsible for managing the recording process.
     */
    public Start(Recorder recorder) {
        this.recorder = recorder;
    }

    /**
     * Executes the start recording command.
     * It checks whether recording is already in progress or if replaying is
     * happening,
     * and starts the recording if none of these conditions are true.
     */
    @Override
    public void execute() {
        if (this.recorder.isRecording()) {
            System.out.println(".... Already recording! ....." + "\n");
        } else if (this.recorder.isReplaying()) {
            System.out.println(".... Cannot start recording while replaying! ....." + "\n");
        } else {
            this.recorder.start();
        }
        System.out.println("Recording started ....." + "\n");
    }

    /**
     * No memento to set for the start recording command.
     */
    public void setMemento(Memento memento) {
        //no memento to set
    }

    /**
     * No memento to return for the start recording command.
     */
    public Memento getMemento() {
        //no memento to return
        return null;
    }
}