package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.interfaces.Recorder;import fr.istic.aco.editor.mementos.Memento;

public class Replay implements Command {
    private Recorder recorder;

    /**
     * Constructor for the replay command.
     * @param recorder The recorder responsible for managing the recorded commands.
     */
    public Replay(Recorder recorder) {
        this.recorder = recorder;
    }

    /**
     * Executes the replay command. If the recorder is already replaying or
     * recording,
     * it prints a corresponding message. Otherwise, it triggers the replay action.
     */
    /**
     * Executes the replay command. If the recorder is already replaying or
     * recording,
     * it prints a corresponding message. Otherwise, it triggers the replay action.
     */
    @Override
    public void execute() {
        if (recorder.isReplaying()) {
        if (recorder.isReplaying()) {
            System.out.println("..... Already replaying commands! ....." + "\n");
        } else if (recorder.isRecording()) {
            System.out.println("..... Cannot replay commands while recording! ....." + "\n");
        } else {
            recorder.replay();
        }
        System.out.println(".... Commands replayed! ......" + "\n");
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