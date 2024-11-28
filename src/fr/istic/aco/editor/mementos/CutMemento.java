package fr.istic.aco.editor.mementos;

/**
 * Memento class to store the state of the selection during a cut operation.
 * It encapsulates the begin and end indices of the selection.
 */
public class CutMemento implements Memento {
    /**
     * The starting index of the selection.
     */
    private int begin;

    /**
     * The ending index of the selection.
     */
    private int end;

    /**
     * Constructor to create a CutMemento with the specified selection indices.
     * 
     * @param begin The starting index of the selection.
     * @param end   The ending index of the selection.
     */
    public CutMemento(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    /**
     * Returns the starting index of the selection.
     * 
     * @return The beginning index of the selection.
     */
    public int getBegin() {
        return begin;
    }

    /**
     * Returns the ending index of the selection.
     * 
     * @return The ending index of the selection.
     */
    public int getEnd() {
        return end;
    }
}
