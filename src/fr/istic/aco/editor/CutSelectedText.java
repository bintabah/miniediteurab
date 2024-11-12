package fr.istic.aco.editor;

public class CutSelectedText implements Command {
    private Engine engine;

    public CutSelectedText(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void execute() {
        engine.cutSelectedText();
    }
    
}
