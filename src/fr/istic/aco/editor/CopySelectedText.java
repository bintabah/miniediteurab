package fr.istic.aco.editor;

public class CopySelectedText implements Command {
    private Engine engine;

    public CopySelectedText(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void execute() {
        this.engine.copySelectedText();
        System.out.println("Selection copied!" + "\n");
    }
}
