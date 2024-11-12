package fr.istic.aco.editor;

public class Insert implements Command {
    private Engine engine;
    private UserInterface ui;

    public Insert(Engine engine,UserInterface ui) {
        this.engine = engine;
        this.ui = ui;

    }

    @Override
    public void execute() {
        ui.getText():
        engine.insert(ui.getText():);
    }
    
}
