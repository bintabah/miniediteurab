package fr.istic.aco.editor;

public class SelectionChange {
    private Engine engine;

    public SelectionChange(Selection selection, Engine engine) {
        this.engine = engine;
    }

    public void execute() {
        engine.getSelection().setBeginIndex(0);
        engine.getSelection().setEndIndex(0);
    }
}
