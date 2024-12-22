package fr.istic.aco.editor.classes;

import java.util.List;
import java.util.ArrayList;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.helpers.Pair;
import fr.istic.aco.editor.interfaces.Recorder;
import fr.istic.aco.editor.mementos.Memento;

/**
 * class Recorder - Manages the recording and replaying of commands.
 */
public class RecorderImpl implements Recorder {
   private boolean recording;
   private boolean replaying;
   private List<Pair<Command, Memento>> commands;

   /**
    * Constructor for the RecorderImpl class.
    */
   public RecorderImpl() {
      this.recording = false;
      this.replaying = false;
      this.commands = new ArrayList<>();
   }

   /**
    * Starts a new command recording.
    */
   public void start() {
      commands.clear();
      this.recording = true;
   }

   /**
    * Checks if the recorder is currently recording commands.
    * 
    * @return true if the recorder is recording, false otherwise.
    */
   public boolean isRecording() {
      return recording;
   }

   /**
    * Checks if the recorder is currently replaying commands.
    * 
    * @return true if the recorder is replaying, false otherwise.
    */
   public boolean isReplaying() {
      return replaying;
   }

   /**
    * Stops the current command recording.
    */
   public void stop() {
      this.recording = false;
   }

   /**
    * Replays the recorded commands in the order they were saved.
    */
   public void replay() {
      this.replaying = true;
      for (Pair<Command, Memento> pair : commands) {
         pair.getFirst().setMemento(pair.getSecond());
         pair.getFirst().execute();
      }
      this.replaying = false;
   }

   /**
    * Saves a command to the current recording.
    *
    * @param C The command to save.
    */
   public void save(Command c) {
      commands.add(new Pair<>(c, c.getMemento()));
   }

   /*
    * Returns the list of commands that have been recorded.
    */
   public List<Pair<Command, Memento>> getCommands() {
      return commands;
   }
}