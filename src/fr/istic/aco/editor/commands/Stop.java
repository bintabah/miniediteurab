package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Recorder;import fr.istic.aco.editor.mementos.Memento;

public class Stop implements Command {
    private Recorder recorder;

    /**
     * Constructor for the stop recording command.
     * @param recorder The recorder responsible for managing the recording process.
     */
    public Stop(Recorder recorder) {
        this.recorder = recorder;
    }

    /**
     * Executes the stop recording command.
     * It checks whether recording is in progress and stops it,
     * or prints an appropriate message if recording was not started or is in replay
     * mode.
     */
    /**
     * Executes the stop recording command.
     * It checks whether recording is in progress and stops it,
     * or prints an appropriate message if recording was not started or is in replay
     * mode.
     */
    @Override
    public void execute() {
        if (!recorder.isRecording()) {
        if (!recorder.isRecording()) {
            System.out.println("..... Recording not started." + "\n");
        } else if (recorder.isReplaying()) {
            System.out.println("..... Cannot stop recording while replaying." + "\n");
        } else {
            recorder.stop();
        }
        System.out.println("..... Recording finished." + "\n");
    }

    public void setMemento(Memento memento) {
        //no memento to set
    }

    public Memento getMemento() {
        //no memento to return
        return null;
        //no memento to set
    }

    public Memento getMemento() {
        //no memento to return
        return null;
    }
}