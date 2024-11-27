package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.mementos.Memento;

public class Stop implements Command {
    private Recorder recorder;
    private Memento m;

    public Stop(Recorder recorder) {
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        if(!recorder.isRecording()) {
            System.out.println("..... Recording not started." + "\n");
        } else if (recorder.isReplaying()) {
            System.out.println("..... Cannot stop recording while replaying." + "\n");
        } else {
            recorder.stop();
        }
        System.out.println("..... Recording finished." + "\n");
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