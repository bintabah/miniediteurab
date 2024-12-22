package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Selection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * EngineTest class
 * Test class for the Engine class
 */
class EngineTest {
    private Engine engine;
    private Selection selection;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        engine = new EngineImpl();
        selection = engine.getSelection();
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
    @DisplayName("Buffer contents must correctly reflect insertions")
    void getBufferContents() {
        assertEquals("", engine.getBufferContents());
        engine.insert("abcdef");
        assertEquals("abcdef", engine.getBufferContents());
    }

    @Test
    @DisplayName("Clipboard contents must update correctly after copying")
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
    @DisplayName("Buffer and clipboard must update correctly after cutting selected text")
    void cutSelectedText() {
        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.cutSelectedText();
        assertEquals("abcde", engine.getClipboardContents());
        assertEquals("f", engine.getBufferContents());
    }

    @Test
    @DisplayName("Clipboard contents must match the selected text after copying")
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
    @DisplayName("Buffer contents must reflect the insertion of clipboard contents at the correct position")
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