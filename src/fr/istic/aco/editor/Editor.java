package fr.istic.aco.editor;

import java.util.logging.Logger;

public class Editor {
    private UserInterface userInterface;
    private Engine engine;
    private Recorder recorder;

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
        userInterface.addCommand("CopySelectedText", new CopySelectedText(engine, recorder));
        userInterface.addCommand("CutSelectedText", new CutSelectedText(engine, recorder));
        userInterface.addCommand("Delete", new Delete(engine, recorder));
        userInterface.addCommand("Insert", new Insert(engine, userInterface,recorder));
        userInterface.addCommand("PasteClipboard", new PasteClipboard(engine, recorder));
        userInterface.addCommand("SelectionChange", new SelectionChange(engine, userInterface, recorder));
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}
