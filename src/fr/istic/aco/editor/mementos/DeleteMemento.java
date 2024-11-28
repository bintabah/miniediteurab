package fr.istic.aco.editor.mementos;

/**
 * Memento class to store the state of the selection during a delete operation.
 * It encapsulates the begin and end indices of the selection.
 */
public class DeleteMemento implements Memento {
    /**
     * The starting index of the selection.
     */
    private int beginIndex;

    /**
     * The ending index of the selection.
     */
    private int endIndex;

    /**
     * Constructor to create a DeleteMemento with the specified selection indices.
     * 
     * @param beginIndex The starting index of the selection.
     * @param endIndex   The ending index of the selection.
     */
    public DeleteMemento(int beginIndex, int endIndex) {
        this.beginIndex = beginIndex;
        this.endIndex = endIndex;
    }

    /**
     * Returns the starting index of the selection.
     * 
     * @return The beginning index of the selection.
     */
    public int getBeginIndex() {
        return beginIndex;
    }

    /**
     * Returns the ending index of the selection.
     * 
     * @return The ending index of the selection.
     */
    public int getEndIndex() {
        return endIndex;
    }
}
