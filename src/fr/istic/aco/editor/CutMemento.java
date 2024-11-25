package fr.istic.aco.editor;

public class CutMemento implements Memento {
    private String text;

    public CutMemento(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
