package fr.istic.aco.editor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class UserInterfaceImplTest {
    private UserInterface userInterface;
    private CopySelectedText copyCommand;
    private Insert insertCommand;
    private SelectionChange selectionChange;
    private Engine engine;
    private Selection selection;

    @BeforeEach
    void setUp() {
        userInterface = new UserInterfaceImpl();
        copyCommand = new CopySelectedText(engine);
        engine = new EngineImpl();
        selection = engine.getSelection();
        insertCommand = new Insert(engine, userInterface);
        selectionChange = new SelectionChange(engine, userInterface);

        userInterface.addCommand("copy", copyCommand);
        userInterface.addCommand("insert", insertCommand);
        userInterface.addCommand("selection", selectionChange);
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
    }
}
