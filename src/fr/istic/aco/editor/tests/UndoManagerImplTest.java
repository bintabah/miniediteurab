package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import fr.istic.aco.editor.*;
import fr.istic.aco.editor.commands.*;

public class UndoManagerImplTest {

    private UserInterface userInterface;
    private UndoManager manager;
    private Engine engine;
    private Recorder recorder;

    private Command insertCommand;
    private Command deleteCommand;
    private Command cutCommand;
    private Command pasteCommand;
    private Command undoCommand;
    private Command redoCommand;
    private Command selectionChange;


    @BeforeEach
    void setUp() {
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();
        recorder = new RecorderImpl();
        manager = new UndoManagerImpl(engine);

        insertCommand = new Insert(engine, userInterface, recorder, manager);
        deleteCommand = new Delete(engine, recorder, manager);
        cutCommand = new CutSelectedText(engine, recorder, manager);
        pasteCommand = new PasteClipboard(engine, recorder, manager);
        undoCommand = new Undo(manager);
        redoCommand = new Redo(manager);
        selectionChange = new SelectionChange(engine, userInterface, recorder, manager);

        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("paste", pasteCommand);
        userInterface.addCommand("undo", undoCommand);
        userInterface.addCommand("redo", redoCommand);
        userInterface.addCommand("select", selectionChange);
    }

    @Test
    public void insertTextAndUndoRedo() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hello", engine.getBufferContents());
    }

    @Test
    public void deleteTextWithUndoRedo() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setBegin(0);
        userInterface.setEnd(1);
        userInterface.playCommand("select");
        userInterface.playCommand("delete");
        assertEquals("ello", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("ello", engine.getBufferContents());
    }

    @Test
    public void cutTextWithUndoRedo() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("hllo", engine.getBufferContents());
        assertEquals("e", engine.getClipboardContents());

        userInterface.playCommand("undo");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hllo", engine.getBufferContents());
    }

    @Test
    public void pasteTextWithUndoRedo() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        userInterface.setBegin(4);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("paste");
        assertEquals("hlloe", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("hllo", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hlloe", engine.getBufferContents());
    }

    @Test
    public void undoRedoAfterMultipleCommands() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setText(" world");
        userInterface.playCommand("insert");
        assertEquals("hello world", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hello world", engine.getBufferContents());
    }

    @Test
    public void undoRedoWithNewCommandInvalidatesRedo() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setText(" world");
        userInterface.playCommand("insert");

        userInterface.playCommand("undo");
        assertEquals("hello", engine.getBufferContents());

        userInterface.setText(" new");
        userInterface.playCommand("insert");
        assertEquals("hello new", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("hello new", engine.getBufferContents());
    }

    @Test
    public void emptyUndoRedoDoesNothing() {
        userInterface.playCommand("undo");
        assertEquals("", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("", engine.getBufferContents());
    }
}
