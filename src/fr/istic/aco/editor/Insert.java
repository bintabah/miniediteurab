package fr.istic.aco.editor;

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
        this.engine.insert(this.userInterface.getText());
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        this.m = new InsertMemento(this.userInterface.getText());
        return m;
    }
}