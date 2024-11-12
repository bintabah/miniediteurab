package fr.istic.aco.editor;

import java.util.HashMap;
import java.util.Map;

public class UserInterfaceImpl implements UserInterface {
    private String text;
    private int begin;
    private int end;
    private Map<String, Command> commands;

    public UserInterfaceImpl() {
        this.text = "";
        this.begin = 0;
        this.end = 0;
        this.commands = new HashMap<String, Command>();
    }

    public void setBegin(int start) {
        this.begin = start;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    /*
     * To retrieve the text
     */
    public String getText() {
        return this.text;
    }

    /*
     * To insert a text
     */
    public void setText(String text) {
        this.text = text;
    }

    /*
     * To launch a command based on its id
     */
    public void playCommand(String id) {
        commands.get(id).execute();
    }

    /*
     * Registers a new keyword/command pair
     *
     * @param keyword a non-null String
     * @param cmd     a non-null Command reference
     * @throws java.lang.IllegalArgumentException for null parameters
     */
    public void addCommand(String keyword, Command cmd) {
        commands.put(keyword, cmd);
    }
}