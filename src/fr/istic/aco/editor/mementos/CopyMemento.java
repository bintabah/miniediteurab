package fr.istic.aco.editor.mementos;

public class CopyMemento implements Memento {
    private int begin;
    private int end;

    public CopyMemento(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    public int getBeginIndex() {
        return begin;
    }
    public int getEndIndex() {
        return end;
    }
}
