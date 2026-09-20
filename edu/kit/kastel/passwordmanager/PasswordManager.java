package edu.kit.kastel.passwordmanager;

import edu.kit.kastel.passwordmanager.commands.CommandHandler;
import edu.kit.kastel.passwordmanager.crypto.DicewareGenerator;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.io.IOException;
import java.nio.file.Paths;
/**
 * Entry point class for PasswordManager application.
 * @author uoycg
 */
public final class PasswordManager {

    private PasswordManager() { }
    /**
     * Main methode that intializes application and starts processing input.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Error, missing path to diceware dictionary");
            return;
        }

        DicewareGenerator diceware;
        try {
            diceware = new DicewareGenerator(Paths.get(args[0]));
        } catch (IOException e) {
            System.out.println("Error, could not read diceware dictionary");
            return;
        }  
        VaultManager vaultManager = new VaultManager(diceware);
        CommandHandler commandHandler = new CommandHandler(vaultManager);
        commandHandler.handleUserInput();
    }
}
