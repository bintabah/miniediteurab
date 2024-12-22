package fr.istic.aco.editor;

import fr.istic.aco.editor.commands.Stop;
import fr.istic.aco.editor.commands.Undo;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.interfaces.UserInterface;
import fr.istic.aco.editor.commands.Start;
import fr.istic.aco.editor.commands.Replay;
import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.RecorderImpl;
import fr.istic.aco.editor.classes.UndoManagerImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Exit;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.Redo;
import fr.istic.aco.editor.commands.SelectionChange;
public class Editor {
    private UserInterface userInterface;
    private Engine engine;
    private Recorder recorder;
    private UndoManager manager;

    /**
     * Runs the editor
     */
    private void run() {
        System.out.println("\n" + ".......... Mini-Editeur AB .........." + "\n");
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();
        recorder = new RecorderImpl();
        manager = new UndoManagerImpl(engine);

        userInterface.setReadStream(System.in);
        configureCommands();

        System.out.println("BufferContents = \"\"" + "\n");
        userInterface.runInvokerLoop();
    }

    /**
     * Define the commands
     */
    private void configureCommands() {
        userInterface.addCommand("copy", new CopySelectedText(engine, recorder, manager));
        userInterface.addCommand("cut", new CutSelectedText(engine, recorder, manager));
        userInterface.addCommand("delete", new Delete(engine, recorder, manager));
        userInterface.addCommand("insert", new Insert(engine, userInterface, recorder, manager));
        userInterface.addCommand("paste", new PasteClipboard(engine, recorder, manager));
        userInterface.addCommand("select", new SelectionChange(engine, userInterface, recorder, manager));
        userInterface.addCommand("start", new Start(recorder));
        userInterface.addCommand("stop", new Stop(recorder));
        userInterface.addCommand("replay", new Replay(recorder));
        userInterface.addCommand("undo", new Undo(manager));
        userInterface.addCommand("redo", new Redo(manager));
        userInterface.addCommand("exit", new Exit());
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}