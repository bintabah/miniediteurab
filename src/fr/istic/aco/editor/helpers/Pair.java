package fr.istic.aco.editor.helpers;

/**
 * The {@code Pair} class represents a pair of elements.
 * It is a generic class that takes two types of elements.
 */
public class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    /*
     * Constructor to create a Pair object.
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