package fr.istic.aco.editor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class UserInterfaceImpl implements UserInterface {
    private String text;
    private int begin;
    private int end;

    private boolean stopLoop;
    private Map<String, Command> commands;
    private InputStream inputStream;
    private BufferedReader bufferedReader;

    public UserInterfaceImpl() {
        this.text = "";
        this.begin = 0;
        this.end = 0;
        this.stopLoop = false;
        this.commands = new HashMap<>();
        this.inputStream = null;
        this.bufferedReader = null;
    }

    /**
     * Retrieves the beginning index or position.
     *
     * @return the beginning index as an integer
     */
    @Override
    public int getBegin() {
        return this.begin;
    }

    /**
     * Retrieves the ending index or position.
     *
     * @return the ending index as an integer
     */
    @Override
    public int getEnd() {
        return this.end;
    }

    /**
     * Retrieves the text.
     *
     * @return the text as a string
     */
    @Override
    public void setBegin(int start) {
        this.begin = start;
    }

    /**
     * Sets the ending index or position.
     *
     * @param end the ending index as an integer
     */
    @Override
    public void setEnd(int end) {
        this.end = end;
    }

    /*
     * To retrieve the text
     */
    @Override
    public String getText() {
        return this.text;
    }

    /*
     * To insert a text
     */
    @Override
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
     * To set the input stream
     */
    @Override
    public void setReadStream(InputStream inputStream) {
        if(inputStream == null) {
            throw new IllegalArgumentException("null inputStream");
        }
        this.inputStream = inputStream;
        this.bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
    }

    /*
     * To run the invoker loop
     */
    @Override
    public void runInvokerLoop() {
        while (!stopLoop) {
            String userInput = null;
            try {
                userInput = readUserInput();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if(userInput == null) {
                stopLoop = true;
                break;
            }
            Command cmdToExecute = commands.get(userInput);
            if (cmdToExecute != null) {
                cmdToExecute.execute();
            }
        }
    }

    /*
     * To stop the invoker loop
     */
    @Override
    public void stopLoop() {
        stopLoop = true;
    }

    /*
     * Reads the user input
     */
    private String readUserInput() throws IOException {
        return bufferedReader.readLine();
    }

    /**
     * Registers a new keyword/command pair
     *
     * @param keyword a non-null String
     * @param cmd     a non-null Command reference
     * @throws java.lang.IllegalArgumentException for null parameters
     */
    @Override
    public void addCommand(String keyword, Command cmd) {
        commands.put(keyword, cmd);
    }
}