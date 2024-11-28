package fr.istic.aco.editor.mementos;

public class SelectionChangeMemento implements Memento {
    private int begin;
    private int end;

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