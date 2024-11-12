package fr.istic.aco.editor;

public class Delete {
    private Engine engine;

    public Delete(Engine engine) {
        this.engine = engine;
    }

    public void execute() {
        engine.delete();
    }
}
