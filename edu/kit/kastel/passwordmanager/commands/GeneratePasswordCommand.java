package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements generate password command.
 * @author uoycg
 */
public final class GeneratePasswordCommand extends Command {
    private static final String NAME = "generate password";
    private static final String REGEX = "generate password \\S+( \\S+)?";
    /**
     * Creates new generate password command.
     * @param cmHandler command handler
     * @param vaultManager vault manager
     */
    public GeneratePasswordCommand(CommandHandler cmHandler, VaultManager vaultManager) {
        super(NAME, REGEX, cmHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        int length = validateInteger(arguments[0]);
        Long seed = arguments[1].length() >= 2 ? validateSeed(arguments[1]) : null;
        System.out.println(vaultmnger.generatePassword(length, seed));
    }
}
