package fr.istic.aco.editor;

public class PasteClipboard implements Command {
    private Engine engine;

    public PasteClipboard(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void execute() {
        engine.pasteClipboard();
    }
}
