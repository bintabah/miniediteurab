package fr.istic.aco.editor.mementos;

public class PasteClipboardMemento implements Memento {
    private int begin;
    private int end;

    public PasteClipboardMemento(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    /*
     * Get the beginIndex of the text where it was pasted.
     */
    public int getBeginIndex() {
        return begin;
    }

    /*
     * Get the endIndex of the text where it was pasted.
     */
    public int getEndIndex() {
        return end;
    }
}