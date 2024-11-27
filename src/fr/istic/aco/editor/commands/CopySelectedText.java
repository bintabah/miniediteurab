package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.mementos.CopyMemento;
import fr.istic.aco.editor.mementos.Memento;

public class CopySelectedText implements Command {
    private Engine engine;
    private Recorder recorder;
    Memento m;

    public CopySelectedText(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        this.engine.copySelectedText();
        System.out.println("Selection copied!" + "\n");
        
        if(recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        this.m = new CopyMemento(this.engine.getSelection().getBeginIndex(), this.engine.getSelection().getEndIndex());
        return m;
    }

    @Override
    public void setMemento(Memento memento) {
        this.engine.getSelection().setBeginIndex(((CopyMemento) memento).getBeginIndex());
        this.engine.getSelection().setEndIndex(((CopyMemento) memento).getEndIndex());
    }

}
