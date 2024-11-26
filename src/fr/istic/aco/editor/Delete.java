package fr.istic.aco.editor;

public class Delete implements Command {
    private Engine engine;

    public Delete(Engine engine) {
        this.engine = engine;
    }

    public void execute() {
        engine.delete();
        System.out.println("Selection deleted!");
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");
    }
}
