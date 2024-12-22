package fr.istic.aco.editor.classes;

import fr.istic.aco.editor.interfaces.Selection;

/**
 * Class SelectionImpl - Manages the selection of text in the buffer
 */
public class SelectionImpl implements Selection {
    private StringBuilder buffer;
    private int beginIndex;
    private int endIndex;
    private final int BUFFER_BEGIN_INDEX;

    /**
     * Constructor for the SelectionImpl class.
     *
     * @param buffer the buffer to be used for selection
     */
    public SelectionImpl(StringBuilder buffer) {
        this.buffer = buffer;
        BUFFER_BEGIN_INDEX = 0;
        beginIndex = BUFFER_BEGIN_INDEX;
        endIndex = buffer.length();
    }

    /**
     * Provides the index of the first character designated
     * by the selection.
     *
     * @return the begin index
     */
    @Override
    public int getBeginIndex() {
        return this.beginIndex;
    }

    /**
     * Provides the index of the first character
     * after the last character designated
     * by the selection.
     *
     * @return the end index
     */
    @Override
    public int getEndIndex() {
        return this.endIndex;
    }

    /**
     * Provides the index of the first character in the buffer
     *
     * @return the buffer's begin index
     */
    @Override
    public int getBufferBeginIndex() {
        return this.BUFFER_BEGIN_INDEX;
    }

    /**
     * Provides the index of the first "virtual" character
     * after the end of the buffer
     *
     * @return the post end buffer index
     */
    @Override
    public int getBufferEndIndex() {
        return this.buffer.length();
    }

    /**
     * Changes the value of the begin index of the selection
     *
     * @param beginIndex, must be within the buffer index range
     * @throws IndexOutOfBoundsException if the beginIndex is out of bounds
     */
    @Override
    public void setBeginIndex(int beginIndex) {
        if (beginIndex < this.BUFFER_BEGIN_INDEX || beginIndex > this.buffer.length()) {
            throw new IndexOutOfBoundsException("beginIndex");
        }
        this.beginIndex = beginIndex;
    }

    /**
     * Changes the value of the end index of the selection
     *
     * @param endIndex, must be within the buffer index range
     * @throws IndexOutOfBoundsException if the beginIndex is out of bounds
     */
    @Override
    public void setEndIndex(int endIndex) {
        if (endIndex > this.buffer.length() || endIndex < this.BUFFER_BEGIN_INDEX || endIndex < this.beginIndex) {
            throw new IndexOutOfBoundsException("endIndex");
        }
        this.endIndex = endIndex;
    }
}