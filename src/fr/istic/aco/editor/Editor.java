package fr.istic.aco.editor;

import java.util.logging.Logger;

public class Editor {
    private UserInterface userInterface;
    private Engine engine;

    /**
     * Runs the editor
     */
    private void run() {
        Logger.getGlobal().info("Starting...");
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();

        userInterface.setReadStream(System.in);
        configureCommands();
        userInterface.runInvokerLoop();
    }

    /**
     * Define the commands
     */
    private void configureCommands() {
        userInterface.addCommand("CopySelectedText", new CopySelectedText(engine));
        userInterface.addCommand("CutSelectedText", new CutSelectedText(engine));
        userInterface.addCommand("Delete", new Delete(engine));
        userInterface.addCommand("Insert", new Insert(engine, userInterface));
        userInterface.addCommand("PasteClipboard", new PasteClipboard(engine));
        userInterface.addCommand("SelectionChange", new SelectionChange(engine, userInterface));
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}
