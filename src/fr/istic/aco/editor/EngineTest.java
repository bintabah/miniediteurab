package fr.istic.aco.editor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EngineTest {

    private Engine engine;
    private Selection selection;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        engine = new EngineImpl();
        selection = engine.getSelection();
    }

    private void todo() {
        fail("Unimplemented test");
    }

    @Test
    @DisplayName("Buffer must be empty after initialisation")
    void getSelection() {
        assertEquals(0,selection.getBeginIndex());
        assertEquals(selection.getBufferBeginIndex(),selection.getBeginIndex());
        assertEquals("",engine.getBufferContents());
    }

    @Test
    void getBufferContents() {
        assertEquals("", engine.getBufferContents());
        engine.insert("Hello, World!");
        assertEquals("Hello, World!", engine.getBufferContents());
    }

    @Test
    void getClipboardContents() {
        assertEquals("", engine.getClipboardContents());
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());
        engine.insert("Hello, World!");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        assertEquals("Hello", engine.getClipboardContents());
    }

    @Test
    void cutSelectedText() {
        engine.insert("Hello, World!");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.cutSelectedText();
        assertEquals("Hello", engine.getClipboardContents());
        assertEquals(", World!", engine.getBufferContents());
    }

    @Test
    void copySelectedText() {
        engine.insert("Hello, World!");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        assertEquals("Hello", engine.getClipboardContents());
    }

    @Test
    void pasteClipboard() {
        engine.insert("Hello, World!");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        selection.setBeginIndex(7);
        selection.setEndIndex(12);
        engine.pasteClipboard();
        assertEquals("Hello, Hello!", engine.getBufferContents());
    }
}
