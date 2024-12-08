package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.EngineImpl;
import fr.istic.aco.editor.RecorderImpl;
import fr.istic.aco.editor.UndoManager;
import fr.istic.aco.editor.UndoManagerImpl;
import fr.istic.aco.editor.UserInterface;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.UserInterfaceImpl;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.CopySelectedText;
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

        userInterface.addCommand("insert", insert);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("select", selectionChange);
        userInterface.addCommand("paste", pasteCommand);
    }

    @Test
    public void testStart() {
        recorder.start();
        assertTrue(recorder.isRecording());
    }

    @Test
    public void testStop() {
        recorder.start();
        recorder.stop();
        assertFalse(recorder.isRecording());
    }

    // @Test
    // public void testSave() {
    // recorder.start();
    // userInterface.setText("salut");
    // userInterface.playCommand("insert");
    // assertEquals(insert, recorder.getCommands().get(0).getFirst());
    // userInterface.setBegin(1);
    // userInterface.setEnd(2);
    // userInterface.playCommand("select");
    // assertEquals(selectionChange, recorder.getCommands().get(1).getFirst());
    // userInterface.playCommand("cut");
    // assertEquals(cutCommand, recorder.getCommands().get(2).getFirst());
    // userInterface.setBegin(5);
    // userInterface.setEnd(5);
    // userInterface.playCommand("paste");
    // assertEquals(pasteCommand, recorder.getCommands().get(3).getFirst());
    // userInterface.playCommand("copy");
    // assertEquals(copyCommand, recorder.getCommands().get(4).getFirst());
    // recorder.stop();
    // assertFalse(recorder.isRecording());
    // assertEquals(5, recorder.getCommands().size());
    // }

    @Test
    public void testReplay() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        recorder.start();
        engine.getSelection().setBeginIndex(1);
        engine.getSelection().setEndIndex(2);
        userInterface.playCommand("cut");
        recorder.stop();
        recorder.replay();
        // userInterface.setText("barry");
        // userInterface.playCommand("insert");
        // recorder.replay();
        // assertEquals("salutbarrysalut", engine.getBufferContents());
    }
}