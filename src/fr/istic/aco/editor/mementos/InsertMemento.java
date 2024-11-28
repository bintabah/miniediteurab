package fr.istic.aco.editor.mementos;

public class InsertMemento implements Memento {
    private String text;

    public InsertMemento(String text) {
        this.text = text;
    }

    /*
     * Get the text that was inserted.
     */
    public String getText() {
        return text;
    }
}