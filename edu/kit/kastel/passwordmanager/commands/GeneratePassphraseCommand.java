package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements generate passphrase command.
 * @author uoycg
 */
public final class GeneratePassphraseCommand extends Command {
    private static final String NAME = "generate passphrase";
    private static final String REGEX = "generate passphrase \\S+( \\S+)?";
    /**
     * Creates new generate passphrase command.
     * @param cmHandler command handler
     * @param vaultMnger vault manager
     */
    public GeneratePassphraseCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        int wordCount = validateInteger(commandArguments[0]);
        Long seed = commandArguments.length >= 2 ? validateSeed(commandArguments[1]) : null;
        System.out.println(vaultmnger.generatePassphrase(wordCount, seed));
    }
}