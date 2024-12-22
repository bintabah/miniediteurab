package fr.istic.aco.editor.helpers;

/**
 * Pair class
 * A simple class to hold two elements of different types
 * @param <T1> the type of the first element
 * @param <T2> the type of the second element
 */
public class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    /**
     * Constructs a new Pair with the specified elements.
     * 
     * @param first  the first element of the pair
     * @param second the second element of the pair
     */
    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Retrieves the first element of the pair.
     * 
     * @return the first element of type {@code T1}
     */
    public T1 getFirst() {
        return first;
    }

    /**
     * Retrieves the second element of the pair.
     * 
     * @return the second element of type {@code T2}
     */
    public T2 getSecond() {
        return second;
    }
}