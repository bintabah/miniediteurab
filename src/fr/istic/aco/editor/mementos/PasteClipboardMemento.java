package fr.istic.aco.editor.mementos;

public class PasteClipboardMemento implements Memento {
    private String text;

    public PasteClipboardMemento(String text) {
        this.text = text;
    }

    /*
     * Get the text of clipboard.
     */
    public String getText() {
        return text;
    }
}