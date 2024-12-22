package fr.istic.aco.editor.classes;

import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.Selection;

/**
 * Main API for the text editing engine
 * @version 1.0
 */
public class EngineImpl implements Engine {
    private String clipBoard;
    private StringBuilder buffer;
    private Selection selection;

    /**
     * Constructor to create an EngineImpl object
     */
    public EngineImpl() {
        this.clipBoard = "";
        this.buffer = new StringBuilder();
        this.selection = new SelectionImpl(this.buffer);
    }

    /**
     * Provides access to the selection control object
     *
     * @return the selection object
     */
    @Override
    public Selection getSelection() {
        return this.selection;
    }

    /**
     * Provides the whole contents of the buffer, adefine the main method as: public
     * static void main(String[] args)s a string
     *
     * @return a copy of the buffer's contents
     */
    @Override
    public String getBufferContents() {
        return this.buffer.toString();
    }

    /**
     * Provides the clipboard contents
     *
     * @return a copy of the clipboard's contents
     */
    @Override
    public String getClipboardContents() {
        return this.clipBoard;
    }

    /**
     * Removes the text within the interval
     * specified by the selection control object,
     * from the buffer.
     */
    @Override
    public void cutSelectedText() {
        this.copySelectedText();
        this.delete();
    }

    /**
     * Copies the text within the interval
     * specified by the selection control object
     * into the clipboard.
     */
    @Override
    public void copySelectedText() {
        this.clipBoard = this.buffer.substring(this.getSelection().getBeginIndex(), this.getSelection().getEndIndex());
    }

    /**
     * Replaces the text within the interval specified by the selection object with
     * the contents of the clipboard.
     */
    @Override
    public void pasteClipboard() {
        this.buffer.replace(this.getSelection().getBeginIndex(), this.getSelection().getEndIndex(), clipBoard);
        int begin = this.getSelection().getBeginIndex() + clipBoard.length();
        this.getSelection().setEndIndex(begin);
        this.getSelection().setBeginIndex(begin);
    }

    /**
     * Inserts a string in the buffer, which replaces the contents of the selection
     *
     * @param s the text to insert
     */
    @Override
    public void insert(String s) {
        this.buffer.replace(this.getSelection().getBeginIndex(), this.getSelection().getEndIndex(), s);
        int begin = this.getSelection().getBeginIndex() + s.length();
        this.getSelection().setEndIndex(begin);
        this.getSelection().setBeginIndex(begin);
    }

    /**
     * Removes the contents of the selection in the buffer
     */
    @Override
    public void delete() {
        this.buffer.delete(this.getSelection().getBeginIndex(), this.getSelection().getEndIndex());
        int start = this.getSelection().getBeginIndex();
        int end = this.getSelection().getEndIndex();
        this.getSelection().setEndIndex(this.getSelection().getEndIndex() - (end - start));
    }

    /**
     * Replaces the contents of the buffer with the given string
     * @param s the text to replace the buffer contents with
     */
    @Override
    public void reset(){
        this.buffer.setLength(0);
        this.clipBoard = "";
        this.selection.setBeginIndex(0);
        this.selection.setEndIndex(0);
    }
}