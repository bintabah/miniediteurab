package fr.istic.aco.editor;

public class DeleteMemento implements Memento {
    private int beginIndex;
    private int endIndex;

    public DeleteMemento(int beginIndex, int endIndex) {
        this.beginIndex = beginIndex;
        this.endIndex = endIndex;
    }

    public int getBeginIndex() {
        return beginIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }
    
}
