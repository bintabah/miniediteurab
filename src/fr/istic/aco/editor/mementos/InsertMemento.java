package fr.istic.aco.editor.mementos;

/**
 * The {@code InsertMemento} class represents a memento for the Insert command.
 * It implements the {@link Memento} interface.
 */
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