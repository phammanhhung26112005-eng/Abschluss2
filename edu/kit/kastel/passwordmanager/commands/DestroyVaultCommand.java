package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

/**
 * Implements destroy vault command.
 * @author uoycg
 */
public final class DestroyVaultCommand extends Command {
    private static final String NAME = "destroy vault";
    private static final String REGEX = "destroy vault \\S+ .+";
    /**
     * Creates new destroy vault commmand instance.
     * @param cmHandler command handler
     * @param vaultMnger vaul manager
     */
    public DestroyVaultCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        String id = commandArguments[0];
        String password = joinFrom(commandArguments, 1);
        vaultmnger.destroyVault(id, password);
    }
}
