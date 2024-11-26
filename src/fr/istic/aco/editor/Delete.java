package fr.istic.aco.editor;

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

        if(recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        return new DeleteMemento(engine.getSelection().getBeginIndex(), engine.getSelection().getEndIndex());
    }
}
