package fr.istic.aco.editor.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Selection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The {@code EngineTest} class tests the functionality of the {@link Engine} interface.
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
    @DisplayName("Selection should correctly initialize and update")
    void getSelection() {
        assertEquals(0,selection.getBeginIndex());
        assertEquals(selection.getBufferBeginIndex(),selection.getBeginIndex());
        assertEquals("",engine.getBufferContents());

        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        assertEquals(0,selection.getBeginIndex());
        assertEquals(5,selection.getEndIndex());

        assertThrows(IndexOutOfBoundsException.class, () -> {
            selection.setBeginIndex(6);
            selection.setEndIndex(2);
        });

        assertThrows(IndexOutOfBoundsException.class, () -> {
            selection.setBeginIndex(0);
            selection.setEndIndex(10);
        });

        selection.setBeginIndex(6);
        selection.setEndIndex(6);
        assertEquals(6, selection.getBeginIndex());
        assertEquals(6, selection.getEndIndex());
    }

    @Test
    @DisplayName("Buffer contents should match insertions")
    void getBufferContents() {
        assertEquals("", engine.getBufferContents());

        engine.insert("abcdef");
        assertEquals("abcdef", engine.getBufferContents());

        engine.insert("123");
        assertEquals("abcdef123", engine.getBufferContents());

        engine.insert("");
        assertEquals("abcdef123", engine.getBufferContents());

        engine.insert("@#\n\t");
        assertEquals("abcdef123@#\n\t", engine.getBufferContents());

        selection.setBeginIndex(selection.getBufferBeginIndex());
        selection.setEndIndex(selection.getBufferEndIndex());
        engine.delete();
        assertEquals("", engine.getBufferContents());
    }

    @Test
    @DisplayName("Clipboard should correctly update after copying selected text")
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

        selection.setBeginIndex(3);
        selection.setEndIndex(3);
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());
    }

    @Test
    @DisplayName("Cutting text should move selected content to clipboard and remove it from the buffer")
    void cutSelectedText() {
        engine.cutSelectedText();
        assertEquals("", engine.getClipboardContents());
        assertEquals("", engine.getBufferContents());

        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.cutSelectedText();
        assertEquals("abcde", engine.getClipboardContents());
        assertEquals("f", engine.getBufferContents());

        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.cutSelectedText();
        assertEquals("", engine.getClipboardContents());
        assertEquals("f", engine.getBufferContents());
    }

    @Test
    @DisplayName("Copying text should retain buffer contents and update clipboard")
    void copySelectedText() {
        assertEquals("", engine.getClipboardContents());
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());

        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        assertEquals("abcdef", engine.getBufferContents());

        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.copySelectedText();
        assertEquals("", engine.getClipboardContents());

        selection.setBeginIndex(selection.getBufferBeginIndex());
        selection.setEndIndex(selection.getBufferEndIndex());
        engine.delete();
        engine.insert("abc\n\tdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(7);
        engine.copySelectedText();
        assertEquals("abc\n\tde", engine.getClipboardContents());

        String largeText = "x".repeat(10000);
        selection.setBeginIndex(selection.getBufferBeginIndex());
        selection.setEndIndex(selection.getBufferEndIndex());
        engine.delete();
        engine.insert(largeText);
        selection.setBeginIndex(0);
        selection.setEndIndex(10000);
        engine.copySelectedText();
        assertEquals(largeText, engine.getClipboardContents());
    }

    @Test
    @DisplayName("Pasting from clipboard should correctly insert content at the selection")
    void pasteClipboard() {
        selection.setBeginIndex(0);
        selection.setEndIndex(0);
        engine.pasteClipboard();
        assertEquals("", engine.getBufferContents());

        engine.insert("abcdef");
        selection.setBeginIndex(0);
        selection.setEndIndex(5);
        engine.copySelectedText();
        selection.setEndIndex(6);
        selection.setBeginIndex(6);
        engine.pasteClipboard();
        assertEquals("abcdefabcde", engine.getBufferContents());

        engine.pasteClipboard();
        assertEquals("abcdefabcdeabcde", engine.getBufferContents());

        selection.setBeginIndex(3);
        selection.setEndIndex(3);
        engine.pasteClipboard();
        assertEquals("abcabcdedefabcdeabcde", engine.getBufferContents());
        
        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.insert(" HADJA ");
        assertEquals("a HADJA bcabcdedefabcdeabcde", engine.getBufferContents());
    }

    @Test
    @DisplayName("Test interleaved operations: insert, copy, cut, and paste in sequence")
    void testInterleavedOperations() {
        engine.insert("abc");
        assertEquals("abc", engine.getBufferContents());
    
        selection.setBeginIndex(1);
        selection.setEndIndex(3);
        engine.copySelectedText();
        assertEquals("bc", engine.getClipboardContents());
    
        engine.cutSelectedText();
        assertEquals("bc", engine.getClipboardContents());
        assertEquals("a", engine.getBufferContents());
    
        selection.setBeginIndex(1);
        selection.setEndIndex(1);
        engine.pasteClipboard();
        assertEquals("abc", engine.getBufferContents());
    }
}