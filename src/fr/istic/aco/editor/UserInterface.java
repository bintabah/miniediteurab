package fr.istic.aco.editor;

public interface UserInterface {
    public void setBegin(int start);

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

    /*
     * Registers a new keyword/command pair
     *
     * @param keyword a non-null String
     * @param cmd     a non-null Command reference
     * @throws java.lang.IllegalArgumentException for null parameters
     */
    public void addCommand(String keyword, Command cmd);
}