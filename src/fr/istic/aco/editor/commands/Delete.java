package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.mementos.DeleteMemento;
import fr.istic.aco.editor.mementos.Memento;

public class Delete implements Command {
    private Engine engine;
    private Recorder recorder;

    public Delete(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    public void execute() {
        engine.delete();
        System.out.println("Selection deleted!");
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");

        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        return new DeleteMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }

    @Override
    public void setMemento(Memento memento) {
        engine.delete();
    }
}
