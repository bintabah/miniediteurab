package fr.istic.aco.editor.helpers;

/**
 * Pair - Represents a pair of elements.
 */
public class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    /**
     * Constructor for the Pair class.
     * @param first The first element of the pair.
     * @param second The second element of the pair.
     */
    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    /*
     * Returns the first element of the pair.
     */
    public T1 getFirst() {
        return first;
    }

    /*
     * Returns the second element of the pair.
     */
    public T2 getSecond() {
        return second;
    }
}