package fr.istic.aco.editor.mementos;

/**
 * The {@code SelectionChangeMemento} class represents a memento for the SelectionChange command.
 * It implements the {@link Memento} interface.
 */
public class SelectionChangeMemento implements Memento {
    private int begin;
    private int end;

    /**
     * Constructor to create a SelectionChangeMemento.
     * @param begin the beginIndex of the selection where it was changed
     * @param end the endIndex of the selection where it was changed
     */
    public SelectionChangeMemento(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    /*
     * Get the beginIndex of the selection where it was changed.
     */
    public int getBeginIndex() {
        return begin;
    }

    /*
     * Get the endIndex of the selection where it was changed.
     */
    public int getEndIndex() {
        return end;
    }
}