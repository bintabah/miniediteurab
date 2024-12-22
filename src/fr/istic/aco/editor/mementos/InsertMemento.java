package fr.istic.aco.editor.mementos;

public class InsertMemento implements Memento {
    private String text;

    /**
     * Constructor to create an InsertMemento.
     * @param text the text that was inserted
     */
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