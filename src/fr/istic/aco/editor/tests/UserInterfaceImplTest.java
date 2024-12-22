package fr.istic.aco.editor.tests;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.RecorderImpl;
import fr.istic.aco.editor.classes.UndoManagerImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.commands.Start;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.interfaces.UserInterface;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * The {@code UserInterfaceImplTest} class tests the functionality of the {@link UserInterfaceImpl} class.
 */
public class UserInterfaceImplTest {
    private UserInterface userInterface;
    private UndoManager manager;
    private Engine engine;
    private Recorder recorder;
    private Command copyCommand;
    private Command insertCommand;
    private Command selectionChange;
    private Command cutCommand;
    private Command pasteCommand;
    private Command deleteCommand;
    private Command startCommand;
    private Command stopCommand;

    @BeforeEach
    void setUp() {
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();
        recorder = new RecorderImpl();
        manager = new UndoManagerImpl(engine);
        copyCommand = new CopySelectedText(engine, recorder, manager);
        deleteCommand = new Delete(engine, recorder, manager);
        insertCommand = new Insert(engine, userInterface, recorder, manager);
        selectionChange = new SelectionChange(engine, userInterface, recorder, manager);
        cutCommand = new CutSelectedText(engine, recorder, manager);
        pasteCommand = new PasteClipboard(engine, recorder, manager);
        startCommand = new Start(recorder);

        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("select", selectionChange);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("paste", pasteCommand);
        userInterface.addCommand("start", startCommand);
        userInterface.addCommand("stop", stopCommand);
    }

    @Test
    @DisplayName("Test inserting text and updating selection")
    public void insertText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        assertEquals(5, engine.getSelection().getBufferEndIndex());
        assertEquals("salut", engine.getBufferContents());
        assertEquals(5, engine.getSelection().getEndIndex());
        assertEquals(5, engine.getSelection().getBeginIndex());

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        assertEquals(1, engine.getSelection().getBeginIndex());
        assertEquals(2, engine.getSelection().getEndIndex());

        userInterface.setText(" bisous ");
        userInterface.playCommand("insert");
        assertEquals("s bisous lut", engine.getBufferContents());
        assertEquals(9, engine.getSelection().getEndIndex());
        assertEquals(12, engine.getSelection().getBufferEndIndex());

        userInterface.setBegin(12);
        userInterface.setEnd(12);
        userInterface.playCommand("select");
        userInterface.setText(" FIN");
        userInterface.playCommand("insert");
    }

    @Test
    @DisplayName("Test deleting text and buffer consistency")
    public void deleteText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("delete");
        assertEquals("slut", engine.getBufferContents());

        userInterface.setText(" HADJA ");
        userInterface.playCommand("insert");
        assertEquals("s HADJA lut", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test copying text to clipboard")
    public void copyText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        assertEquals("salut", engine.getBufferContents());
        assertEquals(1, engine.getSelection().getBeginIndex());
        userInterface.playCommand("copy");
        assertEquals("a", engine.getClipboardContents());
        assertEquals("salut", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test cutting text to clipboard and buffer update")
    public void cutText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        assertEquals("salut", engine.getBufferContents());
        userInterface.playCommand("cut");
        assertEquals("slut", engine.getBufferContents());
        assertEquals("a", engine.getClipboardContents());
    }

    @Test
    @DisplayName("Test pasting text from clipboard into buffer")
    public void pasteText() {
        userInterface.setText("hello");
        userInterface.playCommand("insert");

        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("copy");
        assertEquals("hello", engine.getBufferContents());
        userInterface.setEnd(5);
        userInterface.setBegin(5);
        userInterface.playCommand("select");
        assertEquals("hello", engine.getBufferContents());
        userInterface.playCommand("paste");
        assertEquals("helloe", engine.getBufferContents());
        assertEquals(6, engine.getSelection().getBeginIndex());
        assertEquals(6, engine.getSelection().getEndIndex());
        userInterface.setBegin(5);
        userInterface.setEnd(6);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("e", engine.getClipboardContents());

        userInterface.setBegin(0);
        userInterface.setEnd(0);
        userInterface.playCommand("select");
        assertEquals(0, engine.getSelection().getBeginIndex());
        assertEquals(0, engine.getSelection().getEndIndex());
        userInterface.playCommand("paste");
        assertEquals("ehello", engine.getBufferContents());
        assertEquals(1, engine.getSelection().getBeginIndex());
    }
}