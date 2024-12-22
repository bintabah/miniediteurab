package fr.istic.aco.editor.classes;
 
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;
import java.io.IOException;
import java.io.InputStream;
 
import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.interfaces.UserInterface;
 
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
        Command command = commands.get(id);
        if (command == null) {
            throw new IllegalArgumentException("Command " + id + " not found!");
        }
        command.execute();
        Command command = commands.get(id);
        if (command == null) {
            throw new IllegalArgumentException("Command " + id + " not found!");
        }
        command.execute();
    }
 
    /**
     * To set the input stream
     */
    @Override
    public void setReadStream(InputStream inputStream) {
        if (inputStream == null) {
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
            try {
                String input = readUserInput();
                String[] parts = input.split(" ", 2);
                String commandId = parts[0];
                String commandParam = parts.length > 1 ? parts[1] : null;
    
                if (commandId.equals("insert") && commandParam != null) {
                    setText(commandParam);
                } else if (commandId.equals("select") && commandParam != null) {
                    String[] indices = commandParam.split(" ");
                    if (indices.length == 2) {
                        try {
                            int begin = Integer.parseInt(indices[0]);
                            int end = Integer.parseInt(indices[1]);
                            setBegin(begin);
                            setEnd(end);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid indices for selection.");
                        }
                    } else {
                        System.out.println("Selection command requires two indices.");
                    }
                }
 
                try {
                    playCommand(commandId);
                } catch (Exception e) {
                    System.out.println(e.getMessage() + "\n");
                }
            } catch (IOException e) {
                e.printStackTrace();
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