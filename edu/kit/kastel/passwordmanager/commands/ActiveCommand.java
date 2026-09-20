package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements activate command.
 * @author uoycg
 */
public final class ActiveCommand extends Command {
    private static final String NAME = "activate";
    private static final String REGEX = "activate \\S+ .+";
    /**
     * Creates new activate command.
     * @param cmHandler command handler
     * @param vaultmnger vaul manager instance
     */
    public ActiveCommand(CommandHandler cmHandler, VaultManager vaultmnger) {
        super(NAME, REGEX, cmHandler, vaultmnger);
    }
    
    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        String id = commandArguments[0];
        String password = joinFrom(commandArguments, 1);
        vaultmnger.activate(id, password); 
    }
}
