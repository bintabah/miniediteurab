package fr.istic.aco.editor;

import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;
import java.io.IOException;
import java.io.InputStream;

import fr.istic.aco.editor.commands.Command;

public class UserInterfaceImpl implements UserInterface {
    private String text;
    private int begin;
    private int end;

    private boolean stopLoop;
    private Map<String, Command> commands;
    private Scanner scanner;

    public UserInterfaceImpl() {
        this.text = "";
        this.begin = 0;
        this.end = 0;
        this.stopLoop = false;
        this.commands = new HashMap<>();
        this.scanner = null;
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

    /**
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

    /**
     * To launch a command based on its id
     */
    public void playCommand(String id) {
        commands.get(id).execute();
    }

    /**
     * To set the input stream
     */
    @Override
    public void setReadStream(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("null inputStream");
        }
        this.scanner = new Scanner(inputStream);
    }

    /**
     * To run the invoker loop
     */
    @Override
    public void runInvokerLoop() {
        while (!stopLoop) {
            String userInputLine = null;
            String cmd = null;
            String arg1 = null;
            String arg2 = null;

            try {
                userInputLine = readUserInput();
                Scanner scan = new Scanner(userInputLine);
                if (scan.hasNext()) {
                    cmd = scan.next();
                }
                if (scan.hasNext()) {
                    arg1 = scan.next();
                }
                if (scan.hasNext()) {
                    arg2 = scan.next();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            if (userInputLine == null) {
                stopLoop = true;
                break;
            }

            Command cmdToExecute = commands.get(cmd);
            if (cmdToExecute != null) {
                switch (cmd) {
                    case "insert":
                        this.setText(arg1);
                        break;

                    case "select":
                        this.setBegin(Integer.parseInt(arg1));
                        this.setEnd(Integer.parseInt(arg2));
                        break;

                    default:
                        break;
                }
                cmdToExecute.execute();
            }

        }
    }

    /**
     * To stop the invoker loop
     */
    @Override
    public void stopLoop() {
        stopLoop = true;
    }

    /**
     * Reads the user input
     */
    private String readUserInput() throws IOException {
        if (scanner == null) {
            throw new IllegalArgumentException("null scanner");
        }
        return scanner.nextLine();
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