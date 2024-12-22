package fr.istic.aco.editor.interfaces;

import java.io.InputStream;

import fr.istic.aco.editor.commands.Command;

/**
 * The {@code UserInterface} interface represents a user interface that interacts with the user.
 */
public interface UserInterface {
    /**
     * Retrieves the beginning index or position.
     *
     * @return the beginning index as an integer
     */
    public int getBegin();

    /**
     * Retrieves the ending index or position.
     *
     * @return the ending index as an integer
     */
    public int getEnd();

    /**
     * Sets the beginning index or position.
     *
     * @param start the beginning index as an integer
     */
    public void setBegin(int start);

    /**
     * Sets the ending index or position.
     *
     * @param end the ending index as an integer
     */
    public void setEnd(int end);

    /*
     * To retrieve the text
     */
    public String getText();

    /*
     * To insert a text
     */
    public void setText(String text);

    /*
     * To launch a command based on its id
     */
    public void playCommand(String id);

    /**
     * Registers a new keyword/command pair
     *
     * @param keyword a non-null String
     * @param cmd     a non-null Command reference
     * @throws java.lang.IllegalArgumentException for null parameters
     */
    public void addCommand(String keyword, Command cmd);

    /*
     * To set the scanner to read the input stream
     */
    public void setReadStream(InputStream inputStream);

    /*
     * To run the invoker loop
     */
    public void runInvokerLoop();

    /*
     * To stop the invoker loop
     */
    public void stopLoop();
}