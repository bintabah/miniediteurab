package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.mementos.Memento;

public class Replay implements Command {
    private Recorder recorder;
    private Memento m;

    public Replay(Recorder recorder) {
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        if(recorder.isReplaying()) {
            System.out.println("..... Already replaying commands! ....." + "\n");
        } else if (recorder.isRecording()) {
            System.out.println("..... Cannot replay commands while recording! ....." + "\n");
        } else {
            recorder.replay();
        }
        System.out.println(".... Commands replayed! ......" + "\n");
    }

    @Override
    public Memento getMemento() {
        return m;
    }

    @Override
    public void setMemento(Memento memento) {
        this.m = memento;
    }
}