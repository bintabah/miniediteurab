package fr.istic.aco.editor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class UserInterfaceImplTest {
    private UserInterface userInterface;
    private CopySelectedText copyCommand;
    private Insert insertCommand;
    private SelectionChange selectionChange;
    private Command cutCommand;

    private Engine engine;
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

        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("selection", selectionChange);
        userInterface.addCommand("delete", deleteCommand);
        userInterface.addCommand("cut", cutCommand);
    }

    @Test
    public void insertText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        assertEquals("salut", engine.getBufferContents());
        assertEquals(5, engine.getSelection().getEndIndex());
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("selection");
        assertEquals(1, engine.getSelection().getBeginIndex());
        userInterface.setText(" bisous ");
        userInterface.playCommand("insert");
        assertEquals("s bisous lut", engine.getBufferContents());
        assertEquals(9, engine.getSelection().getEndIndex());
        assertEquals(9,engine.getSelection().getBeginIndex());
    }

    @Test
    public void deleteText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("selection");
        userInterface.playCommand("delete");
        assertEquals("slut", engine.getBufferContents());
        userInterface.setText(" HADJA ");
        userInterface.playCommand("insert");
        assertEquals("s HADJA lut", engine.getBufferContents());
    }

    @Test
    public void copyText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("selection");
        assertEquals("salut", engine.getBufferContents());
        assertEquals(1, engine.getSelection().getBeginIndex());
        userInterface.playCommand("copy");
        assertEquals("a", engine.getClipboardContents());
        assertEquals("salut", engine.getBufferContents());
    }

    @Test
    public void cutText() {
        userInterface.setText("salut");
        userInterface.playCommand("insert");
        userInterface.setBegin(1);
        userInterface.setEnd(2);
        userInterface.playCommand("selection");
        assertEquals("salut", engine.getBufferContents());
        userInterface.playCommand("cut");
        assertEquals("slut", engine.getBufferContents());
        assertEquals("a", engine.getClipboardContents());
        
    }
}
