package fr.istic.aco.editor.interfaces;

import fr.istic.aco.editor.commands.Command;

/**
 * Interface Recorder - Gère l'enregistrement et la relecture des commandes.
 */
public interface Recorder {

   /**
    * Starts a new command recording.
    * All commands executed after this method is called will be recorded.
    */
   public void start();

   /**
    * Stops the current command recording.
    * Commands executed after stopping will not be recorded.
    */
   public void stop();

   /**
    * Replays the recorded commands.
    * Executes all recorded commands in the order they were saved.
    */
   public void replay();

   /**
    * Saves a command to the current recording.
    *
    * @param C The command to save. It must implement the {@link Command} interface.
    */
   public void save(Command C);

   /**
    * Checks if the recorder is currently recording commands.
    * @return true if the recorder is recording, false otherwise.
    */
   public boolean isRecording();

   /**
    * Checks if the recorder is currently replaying commands.
    * @return true if the recorder is replaying, false otherwise.
    */
   public boolean isReplaying();
}
