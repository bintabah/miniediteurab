package fr.istic.aco.editor;

import fr.istic.aco.editor.classes.EngineImpl;
import fr.istic.aco.editor.classes.UserInterfaceImpl;
import fr.istic.aco.editor.commands.CopySelectedText;
import fr.istic.aco.editor.commands.CutSelectedText;
import fr.istic.aco.editor.commands.Delete;
import fr.istic.aco.editor.commands.Insert;
import fr.istic.aco.editor.commands.PasteClipboard;
import fr.istic.aco.editor.commands.SelectionChange;
import fr.istic.aco.editor.interfaces.Engine;
import fr.istic.aco.editor.interfaces.UserInterface;

/**
 * Editor class
 * Main class to run the editor
 */
public class Editor {
    private UserInterface userInterface;
    private Engine engine;

    /**
     * Welcome message
     */
    private void welcomeMessage(){
        System.out.println("\n" + ".......... Mini-Editeur AB .........." + "\n");

        System.out.println("^^^ LISTE DES COMMANDES DISPONIBLES ^^^");
        System.out.println("insert <texte> : Insérer du texte dans le buffer.");
        System.out.println("select <début> <fin> : Sélectionner une portion du texte.");
        System.out.println("cut : Couper le texte sélectionné et le placer dans le presse-papier.");
        System.out.println("copy : Copier le texte sélectionné dans le presse-papier.");
        System.out.println("paste : Insérer le contenu du presse-papier à l’endroit sélectionné.");
        System.out.println("delete : Supprimer le texte sélectionné.");
        System.out.println("exit : Quitter le programme.\n");

        System.out.println("............ Let's start! ............\n");
    }

    /**
     * Runs the editor
     */
    private void run() {
        welcomeMessage();
        userInterface = new UserInterfaceImpl();
        engine = new EngineImpl();

        userInterface.setReadStream(System.in);
        configureCommands();

        System.out.println("BufferContents = " + "\n");
        userInterface.runInvokerLoop();
    }

    /**
     * Define the commands
     */
    private void configureCommands() {
        userInterface.addCommand("copy", new CopySelectedText(engine));
        userInterface.addCommand("cut", new CutSelectedText(engine));
        userInterface.addCommand("delete", new Delete(engine));
        userInterface.addCommand("insert", new Insert(engine, userInterface));
        userInterface.addCommand("paste", new PasteClipboard(engine));
        userInterface.addCommand("select", new SelectionChange(engine, userInterface));
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {
        Editor client = new Editor();
        client.run();
    }
}
