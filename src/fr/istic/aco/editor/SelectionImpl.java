package fr.istic.aco.editor;

public class SelectionImpl implements Selection {
    private StringBuilder buffer;

    private final int bufferBeginIndex;
    private final int bufferEndIndex;

    private int beginIndex;
    private int endIndex;

    public SelectionImpl(StringBuilder buffer) {
        this.buffer = buffer;
        bufferBeginIndex = 0;
        bufferEndIndex = buffer.length();
        beginIndex = 0;
        endIndex = 1;
    }

    /**
     * Provides the index of the first character designated
     * by the selection.
     *
     * @return
     */
    @Override
    public int getBeginIndex(){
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
    public int getEndIndex(){
        return this.endIndex;
    }

    /**
     * Provides the index of the first character in the buffer
     *
     * @return the buffer's begin index
     */
    @Override
    public int getBufferBeginIndex(){
        return this.bufferBeginIndex;
    }

    /**
     * Provides the index of the first "virtual" character
     * after the end of the buffer
     *
     * @return the post end buffer index
     */
    @Override
    public int getBufferEndIndex(){
        return this.bufferEndIndex;
    }

    /**
     * Changes the value of the begin index of the selection
     *
     * @param beginIndex, must be within the buffer index range
     * @throws IndexOutOfBoundsException if the beginIndex is out of bounds
     */
    @Override
    public void setBeginIndex(int beginIndex){
        try {
            if (beginIndex < this.bufferBeginIndex || beginIndex > this.bufferEndIndex) {
                throw new IndexOutOfBoundsException();
            }
            this.beginIndex = beginIndex;
        } catch (IndexOutOfBoundsException e) {
            System.out.println("IndexOutOfBoundsException");
        }
    }

    /**
     * Changes the value of the end index of the selection
     *
     * @param endIndex, must be within the buffer index range
     * @throws IndexOutOfBoundsException if the beginIndex is out of bounds
     */
    @Override
    public void setEndIndex(int endIndex){
        try {
            if (endIndex > this.endIndex) {
                throw new IndexOutOfBoundsException();
            } else if (endIndex <= this.getBufferEndIndex()){
                this.endIndex = endIndex;
            } 
        } catch (IndexOutOfBoundsException e) {
            System.out.println("IndexOutOfBoundsException");
        }
    }
}
