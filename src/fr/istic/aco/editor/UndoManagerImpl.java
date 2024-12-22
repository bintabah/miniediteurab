package fr.istic.aco.editor;

import java.util.ArrayList;
import java.util.List;

import fr.istic.aco.editor.commands.Command;
import fr.istic.aco.editor.mementos.Memento;

public class UndoManagerImpl implements UndoManager {
    List<Pair<Command, Memento>> pastCommands;
    List<Pair<Command, Memento>> futureCommands;
    private Engine engine;
    private boolean isReplaying = false;

    public UndoManagerImpl(Engine engine) {
        this.pastCommands = new ArrayList<>();
        this.futureCommands = new ArrayList<>();
        this.engine = engine;
    }

    /**
     * Stocke une commande et son memento dans le gestionnaire d'annulation.
     * @param command
     */
    public void store(Pair<Command, Memento> command) {
        pastCommands.add(command);
        futureCommands.clear(); // Effacer les commandes futures lorsqu'une nouvelle commande est stockée
        logCommandsState("store");
    }

    /**
     * Annule la dernière commande.
     */
    public void undo(){
        if (!pastCommands.isEmpty()) {
            Pair<Command, Memento> lastCommand = pastCommands.remove(pastCommands.size() - 1);
            futureCommands.add(0, lastCommand);
            resetEngineAndReapply();
            logCommandsState("Undo");
        } else {
            System.out.println("Aucune commande à annuler. Réinitialisation du moteur.");
            logCommandsState("Undo (empty pastCommands)");
        }
    }

    /**
     * Refait la dernière commande annulée.
     */
    public void redo() {
        if (!futureCommands.isEmpty()) {
            isReplaying = true; // Active le mode replay
            Pair<Command, Memento> commandToRedo = futureCommands.remove(0);
            pastCommands.add(commandToRedo);
            commandToRedo.getFirst().setMemento(commandToRedo.getSecond());
            commandToRedo.getFirst().execute();
            isReplaying = false; // Désactive le mode replay
            logCommandsState("Redo");
        } else {
            System.out.println("Aucune commande à refaire.");
            logCommandsState("Redo (empty futureCommands)");
        }
    }

    @Override
    public boolean isReplaying() {
        return isReplaying;
    }

    private void resetEngineAndReapply() {
        isReplaying = true; // Active le mode replay
        engine.reset(); 
        for (Pair<Command, Memento> command : pastCommands) {
            command.getFirst().setMemento(command.getSecond());
            command.getFirst().execute();
        }
        isReplaying = false; // Désactive le mode replay
    }

    /**
     * Enregistre l'état actuel des listes de commandes passées et futures.
     * 
     * @param operation L'opération effectuée (undo, redo, store).
     */
    private void logCommandsState(String operation) {
        System.out.println("Opération: " + operation);
        System.out.println("Commandes passées: ");
        for (Pair<Command, Memento> command : pastCommands) {
            System.out.println(" - " + command.getFirst().getClass().getSimpleName());
        }
        System.out.println("Commandes futures: ");
        for (Pair<Command, Memento> command : futureCommands) {
            System.out.println(" - " + command.getFirst().getClass().getSimpleName());
        }
        System.out.println("BufferContents: " + "\"" + engine.getBufferContents() + "\"");
        System.out.println("------------------------------------------");
    }
}