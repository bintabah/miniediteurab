package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.RecorderImpl;
import fr.istic.aco.editor.classes.UndoManagerImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.*;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.interfaces.UserInterface;

/**
 * The {@code UndoManagerImplTest} class tests the functionality of the {@link UndoManagerImpl} class.
 */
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
    private Command copyCommand;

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
        copyCommand = new CopySelectedText(engine, recorder, manager);

        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("paste", pasteCommand);
        userInterface.addCommand("undo", undoCommand);
        userInterface.addCommand("redo", redoCommand);
        userInterface.addCommand("select", selectionChange);
        userInterface.addCommand("copy", copyCommand);
    }

    @Test
    @DisplayName("Test insertion of text and undo/redo")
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
    @DisplayName("Test deletion of text with undo/redo")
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
    @DisplayName("Test cutting text with undo/redo")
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
    @DisplayName("Test pasting text with undo/redo")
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
    @DisplayName("Test undo/redo after multiple commands")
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
    @DisplayName("Test undo/redo with new command invalidating redo")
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
    @DisplayName("Test empty undo/redo does nothing")
    public void emptyUndoRedoDoesNothing() {
        userInterface.playCommand("undo");
        assertEquals("", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test copying text")
    public void copyText() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("copy");

        assertEquals("ell", engine.getClipboardContents());
        assertEquals("hello", engine.getBufferContents());

        userInterface.setBegin(5);
        userInterface.setEnd(5);
        userInterface.playCommand("select");
        userInterface.playCommand("paste");

        assertEquals("helloell", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test interleaved operations")
    public void interleavedOperations() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");
        assertEquals("hello", engine.getBufferContents());

        userInterface.setBegin(1);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("copy");
        assertEquals("ell", engine.getClipboardContents());

        userInterface.setBegin(0);
        userInterface.setEnd(1);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("ello", engine.getBufferContents());
        assertEquals("h", engine.getClipboardContents());

        userInterface.setBegin(4);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("paste");
        assertEquals("elloh", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("ello", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("elloh", engine.getBufferContents());

        userInterface.setBegin(3);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("delete");
        assertEquals("ellh", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("elloh", engine.getBufferContents());

        userInterface.setText(" world");
        userInterface.playCommand("insert");
        assertEquals("ell worldh", engine.getBufferContents());

        userInterface.playCommand("undo");
        assertEquals("elloh", engine.getBufferContents());

        userInterface.playCommand("redo");
        assertEquals("ell worldh", engine.getBufferContents());
    }
}
