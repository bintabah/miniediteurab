package fr.istic.aco.editor;

import fr.istic.aco.editor.commands.Stop;
import fr.istic.aco.editor.commands.Start;
import fr.istic.aco.editor.commands.Replay;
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
        System.out.println("\n" + ".......... Mini-Editeur AB - v1.0 .........." + "\n");
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();
        recorder = new RecorderImpl();

        userInterface.setReadStream(System.in);
        configureCommands();

        System.out.println("BufferContents = " + "\n");
        userInterface.runInvokerLoop();
    }

    /**
     * Define the commands
     */
    private void configureCommands() {
        userInterface.addCommand("copy", new CopySelectedText(engine, recorder));
        userInterface.addCommand("cut", new CutSelectedText(engine, recorder));
        userInterface.addCommand("delete", new Delete(engine, recorder));
        userInterface.addCommand("insert", new Insert(engine, userInterface, recorder));
        userInterface.addCommand("paste", new PasteClipboard(engine, recorder));
        userInterface.addCommand("select", new SelectionChange(engine, userInterface, recorder));
        userInterface.addCommand("start", new Start(recorder));
        userInterface.addCommand("stop", new Stop(recorder));
        userInterface.addCommand("replay", new Replay(recorder));
        //userInterface.addCommand("undo", new Undo(engine));
        //userInterface.addCommand("redo", new Redo(engine));
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}