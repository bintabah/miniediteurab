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
        setUp();
        assertEquals(0,selection.getBeginIndex());
        assertEquals(selection.getBufferBeginIndex(),selection.getBeginIndex());
        assertEquals("",engine.getBufferContents());
    }

    @Test
    void getBufferContents() {
        setUp();
        assertEquals("", engine.getBufferContents());
        engine.insert("abcdedf");
        assertEquals("abcdef", engine.getBufferContents());
    }

    @Test
    void getClipboardContents() {
        setUp();
        assertEquals("", engine.getClipboardContents());
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());
        engine.insert("abcdedf");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        assertEquals("abcde", engine.getClipboardContents());
    }

    @Test
    void cutSelectedText() {
        setUp();
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.cutSelectedText();
        assertEquals("abcde", engine.getClipboardContents());
        assertEquals("f", engine.getBufferContents());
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
