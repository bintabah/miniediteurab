package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.Test;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UserInterface;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

/**
 * UserInterfaceImplTest class
 * Test class for the UserInterfaceImpl class
 */
public class UserInterfaceImplTest {
    private UserInterface userInterface;
    private Engine engine;

    private Command copyCommand;
    private Command insertCommand;
    private Command selectionChange;
    private Command cutCommand;
    private Command pasteCommand;
    private Command deleteCommand;

    @BeforeEach
    void setUp() {
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();
        copyCommand = new CopySelectedText(engine);
        deleteCommand = new Delete(engine);
        insertCommand = new Insert(engine, userInterface);
        selectionChange = new SelectionChange(engine, userInterface);
        cutCommand = new CutSelectedText(engine);
        pasteCommand = new PasteClipboard(engine);

        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("select", selectionChange);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("paste", pasteCommand);
    }

    @Test
    @DisplayName("Test inserting text into the buffer and updating the selection")
    public void insertText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");

        assertEquals(5, engine.getSelection().getBufferEndIndex());

        assertEquals("salut", engine.getBufferContents());
        assertEquals(5, engine.getSelection().getEndIndex());
        assertEquals(5, engine.getSelection().getBeginIndex());
        userInterface.setText("bisous");
        userInterface.playCommand("insert");
        assertEquals("salutbisous", engine.getBufferContents());
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("select");
        assertEquals(1, engine.getSelection().getBeginIndex());
        userInterface.setText(" bisous ");
        userInterface.playCommand("insert");
        assertEquals("s bisous lutbisous", engine.getBufferContents());
        assertEquals(9, engine.getSelection().getEndIndex());

        assertEquals(18, engine.getSelection().getBufferEndIndex());

        userInterface.setBegin(12);
        userInterface.setEnd(12);
        userInterface.playCommand("select");
        userInterface.setText(" FIN");
        userInterface.playCommand("insert");
    }

    @Test
    @DisplayName("Test deleting selected text from the buffer")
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
    @DisplayName("Test copying selected text to the clipboard")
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
    @DisplayName("Test cutting selected text and saving it to the clipboard")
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
    @DisplayName("Test pasting clipboard content into the buffer at the selection")
    public void pasteText(){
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
