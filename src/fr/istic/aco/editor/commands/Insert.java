package fr.istic.aco.editor.commands;

import java.util.logging.Logger;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.UserInterface;
import fr.istic.aco.editor.mementos.InsertMemento;
import fr.istic.aco.editor.mementos.Memento;

public class Insert implements Command {
    private Engine engine;
    private UserInterface userInterface;
    private Recorder recorder;
    private Memento m;

    public Insert(Engine engine, UserInterface userInterface, Recorder recorder) {
        this.engine = engine;
        this.userInterface = userInterface;
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        if (recorder.isRecording()) {
            recorder.save(this);
        }else if (recorder.isReplaying()) {
            System.out.println("Replaying Insert Command");
        }
        this.engine.insert(this.userInterface.getText());
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");

    }

    @Override
    public Memento getMemento() {
        this.m = new InsertMemento(this.userInterface.getText());
        return m;
    }

    @Override
    public void setMemento(Memento memento) {
        this.m = memento;
        this.userInterface.setText(((InsertMemento) memento).getText());
    }
}