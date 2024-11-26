package fr.istic.aco.editor;

import java.util.logging.Logger;

import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;

public class Editor {
    private UserInterface userInterface;
    private Engine engine;
    private Recorder recorder;

    /**
     * Runs the editor
     */
    private void run() {
        System.out.println("\n" + ".......... Mini-Editeur AB .........." + "\n");
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();

        userInterface.setReadStream(System.in);
        configureCommands();

        System.out.println("BufferContents = " + "\n");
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
