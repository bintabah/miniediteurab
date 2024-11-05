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
        engine.insert("abcdedf");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        assertEquals(0,selection.getBeginIndex());
        assertEquals(5,selection.getEndIndex());
    }

    @Test
    void getBufferContents() {
        assertEquals("", engine.getBufferContents());
        engine.insert("abcdedf");
        assertEquals("abcdedf", engine.getBufferContents());
    }

    @Test
    void getClipboardContents() {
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
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.cutSelectedText();
        assertEquals("abcde", engine.getClipboardContents());
        assertEquals("f", engine.getBufferContents());
    }

    @Test
    void copySelectedText() {
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        assertEquals("abcde", engine.getClipboardContents());
    }

    @Test
    void pasteClipboard() {
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        selection.setBeginIndex(6);
        selection.setEndIndex(6);
        engine.pasteClipboard();
        assertEquals("abcdabcdef", engine.getBufferContents());
    }
}
