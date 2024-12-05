package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;

public class Delete implements Command {
    private Engine engine;

    public Delete(Engine engine) {
        this.engine = engine;
    }

    public void execute() {
        engine.delete();
        System.out.println("Selection deleted!");
        System.out.println("BufferContents:" + "\"" + this.engine.getBufferContents() + "\"" + " \n");
    }
}
