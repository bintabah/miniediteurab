package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.RecorderImpl;
import fr.istic.aco.editor.classes.UndoManagerImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.Replay;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.commands.Start;
import fr.istic.aco.editor.commands.Stop;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UndoManager;
import fr.istic.aco.editor.interfaces.UserInterface;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.CopySelectedText;

/**
 * The {@code RecorderImplTest} class tests the functionality of the {@link RecorderImpl} class.
 */
public class RecorderImplTest {
    private RecorderImpl recorder;
    private Engine engine;
    private UserInterface userInterface;
    private UndoManager manager;
    private Command insert;
    private Command cutCommand;
    private Command copyCommand;
    private Command selectionChange;
    private Command pasteCommand;
    private Command deleteCommand;
    private Command startCommand;
    private Command stopCommand;
    private Command replayCommand;

    @BeforeEach
    void setUp() {
        this.recorder = new RecorderImpl();
        this.engine = new EngineImpl();
        this.userInterface = new UserInterfaceImpl();
        this.manager = new UndoManagerImpl(engine);
        this.insert = new Insert(engine, userInterface, recorder, manager);
        this.cutCommand = new CutSelectedText(engine, recorder, manager);
        this.copyCommand = new CopySelectedText(engine, recorder, manager);
        this.selectionChange = new SelectionChange(engine, userInterface, recorder, manager);
        this.pasteCommand = new PasteClipboard(engine, recorder, manager);
        this.deleteCommand = new Delete(engine, recorder, manager);
        this.startCommand = new Start(recorder);
        this.stopCommand = new Stop(recorder);
        this.replayCommand = new Replay(recorder);

        userInterface.addCommand("insert", insert);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("select", selectionChange);
        userInterface.addCommand("paste", pasteCommand);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("start", startCommand);
        userInterface.addCommand("stop", stopCommand);
        userInterface.addCommand("replay", replayCommand);
    }

    @Test
    @DisplayName("Test that recorder starts recording commands")
    public void testStart() {
        userInterface.playCommand("start");
        assertTrue(recorder.isRecording());
    }

    @Test
    @DisplayName("Test that recorder stops recording commands")
    public void testStop() {
        userInterface.playCommand("start");
        userInterface.playCommand("stop");
        assertFalse(recorder.isRecording());
    }

    @Test
    @DisplayName("Test saving commands while recording")
    public void testSave() {
        userInterface.playCommand("start");

        userInterface.setText("hello");
        userInterface.playCommand("insert");
        assertEquals("hello", engine.getBufferContents());

        userInterface.setBegin(0);
        userInterface.setEnd(5);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("", engine.getBufferContents());
        assertEquals("hello", engine.getClipboardContents());

        userInterface.playCommand("paste");
        assertEquals("hello", engine.getBufferContents());

        userInterface.playCommand("stop");
        assertFalse(recorder.isRecording());

        userInterface.setBegin(0);
        userInterface.setEnd(5);
        userInterface.playCommand("select");
        userInterface.playCommand("delete");
        userInterface.playCommand("replay");
        assertEquals("hello", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test replay of recorded commands")
    public void testReplay() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        assertEquals("salut", engine.getBufferContents());

        userInterface.playCommand("start");
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("slut", engine.getBufferContents());
        assertEquals("a", engine.getClipboardContents());
        userInterface.playCommand("stop");

        userInterface.playCommand("replay");
        assertEquals("sut", engine.getBufferContents());
        assertEquals("l", engine.getClipboardContents());
    }

    @Test
    @DisplayName("Test interleaved operations with recorder: insert, cut, copy, paste, and replay")
    public void testInterleavedOperations() {
        userInterface.playCommand("start");

        userInterface.setText("hello");
        userInterface.playCommand("insert");
        assertEquals("hello", engine.getBufferContents());

        userInterface.setBegin(1);
        userInterface.setEnd(4);
        userInterface.playCommand("select");
        userInterface.playCommand("cut");
        assertEquals("ho", engine.getBufferContents());
        assertEquals("ell", engine.getClipboardContents());

        userInterface.setBegin(2);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        userInterface.playCommand("paste");
        assertEquals("hoell", engine.getBufferContents());
        userInterface.playCommand("stop");

        userInterface.setBegin(0);
        userInterface.setEnd(5);
        userInterface.playCommand("select");
        userInterface.playCommand("delete");
        assertEquals("", engine.getBufferContents());

        userInterface.playCommand("replay");
        assertEquals("hoell", engine.getBufferContents());
    }
}