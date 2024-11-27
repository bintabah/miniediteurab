package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UserInterface;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.SelectionChangeMemento;

public class SelectionChange implements Command {
    private Engine engine;
    private UserInterface userInterface;
    private Recorder recorder;

    public SelectionChange(Engine engine, UserInterface userInterface, Recorder recorder) {
        this.engine = engine;
        this.userInterface = userInterface;
        this.recorder = recorder;
    }

    public void execute() {
        engine.getSelection().setBeginIndex(userInterface.getBegin());
        engine.getSelection().setEndIndex(userInterface.getEnd());
        System.out.println("Selection done!" + "\n");

        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        return new SelectionChangeMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }

    @Override
    public void setMemento(Memento memento) {
        SelectionChangeMemento selectionChangeMemento = (SelectionChangeMemento) memento;
        engine.getSelection().setBeginIndex(selectionChangeMemento.getBeginIndex());
        engine.getSelection().setEndIndex(selectionChangeMemento.getEndIndex());
    }
}
