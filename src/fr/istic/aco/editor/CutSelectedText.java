package fr.istic.aco.editor;

public class CutSelectedText implements Command {
    private Engine engine;
    private Recorder recorder;
    private Memento m;

    public CutSelectedText(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        engine.cutSelectedText();
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        Selection selection = engine.getSelection();
        return new CutMemento(selection.getBeginIndex(), selection.getEndIndex());
    }
}
