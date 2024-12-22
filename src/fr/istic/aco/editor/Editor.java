package fr.istic.aco.editor;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UserInterface;

public class Editor {
    private UserInterface userInterface;
    private Engine engine;

    /**
     * Runs the editor
     */
    private void run() {
        System.out.println("\n" + ".......... Mini-Editeur AB - v1.0 .........." + "\n");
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
        userInterface.addCommand("copy", new CopySelectedText(engine));
        userInterface.addCommand("cut", new CutSelectedText(engine));
        userInterface.addCommand("delete", new Delete(engine));
        userInterface.addCommand("insert", new Insert(engine, userInterface));
        userInterface.addCommand("paste", new PasteClipboard(engine));
        userInterface.addCommand("select", new SelectionChange(engine, userInterface));
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}
