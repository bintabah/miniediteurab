package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.EngineImpl;
import fr.istic.aco.editor.Selection;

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
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        assertEquals(0,selection.getBeginIndex());
        assertEquals(5,selection.getEndIndex());
    }

    @Test
    void getBufferContents() {
        assertEquals("", engine.getBufferContents());
        engine.insert("abcdef");
        assertEquals("abcdef", engine.getBufferContents());
    }

    @Test
    void getClipboardContents() {
        assertEquals("", engine.getClipboardContents());
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());
        engine.insert("abcdef");
        engine.insert("abcdef");
        assertEquals("abcdefabcdef", engine.getBufferContents());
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
        assertEquals("abcdef", engine.getBufferContents());
        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());
    }

    @Test
    void pasteClipboard() {
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        selection.setEndIndex(6);
        selection.setBeginIndex(6);
        engine.pasteClipboard();
        assertEquals("abcdefabcde", engine.getBufferContents());
        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.insert(" HADJA ");
        assertEquals("a HADJA bcdefabcde", engine.getBufferContents());
    }
}