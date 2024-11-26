package fr.istic.aco.editor.mementos;

public class CutMemento implements Memento {
    private int begin;
    private int end;

    public CutMemento(int begin, int end) {
        this.begin = begin;
        this.end = end;
    }

    public int getBegin() {
        return begin;
    }

    public int getEnd() {
        return end;
    }
}